#!/usr/bin/env python3
"""
Valida las carpetas por sector de `data/` y regenera el consolidado.

Estructura de datos (una carpeta por sector, nombrada con el código de
3 letras que se teclea en el buscador, p. ej. `agr` = agrario):

    data/sectores.csv                  catálogo código -> sector -> carpeta
    data/agr/agr.csv  data/agr/agr.json
    data/agu/agu.csv  data/agu/agu.json
    ... (una carpeta por cada código de sector)
    data/empresas_publicas_espana.csv  consolidado (generado, no editar a mano)
    data/empresas_publicas_espana.json consolidado (generado, no editar a mano)

Uso:
    python3 tools/clasificar_por_sector.py            # valida y regenera
    python3 tools/clasificar_por_sector.py --check    # solo valida (CI)

Para añadir una entidad: edítala en el CSV de su sector (data/<cod>/<cod>.csv),
respeta el `codigo_sector` de la carpeta y ejecuta este script.
"""
import argparse, csv, json, sys
from pathlib import Path

RAIZ = Path(__file__).resolve().parent.parent
DATA = RAIZ / "data"
CAMPOS = ["id", "codigo_sector", "nombre", "tipo", "ambito", "sector_actividad",
          "organismo_adscripcion", "direccion", "telefono", "email", "web",
          "persona_referencia", "estado", "fuente_url", "fecha_verificacion"]

def leer_catalogo():
    f = DATA / "sectores.csv"
    if not f.exists():
        sys.exit(f"Falta el catálogo {f}")
    with open(f, encoding="utf-8") as fh:
        return [(r["codigo_sector"].strip(), r["sector"].strip()) for r in csv.DictReader(fh)]

def cargar_por_sector(catalogo):
    errores, todas = [], []
    vistos = {}
    for cod, nombre in catalogo:
        carpeta = DATA / cod
        fichero = carpeta / f"{cod}.csv"
        if not carpeta.is_dir():
            errores.append(f"[{cod}] falta la carpeta {carpeta}"); continue
        if not fichero.exists():
            errores.append(f"[{cod}] falta {fichero}"); continue
        with open(fichero, encoding="utf-8") as fh:
            filas = list(csv.DictReader(fh))
        if not filas:
            errores.append(f"[{cod}] el sector {nombre} está vacío")
        for r in filas:
            if r["codigo_sector"].strip() != cod:
                errores.append(f"[{cod}] id {r.get('id')}: codigo_sector={r['codigo_sector']!r} no coincide con la carpeta")
            if not r["nombre"].strip() or not r["fuente_url"].strip():
                errores.append(f"[{cod}] id {r.get('id')}: faltan nombre o fuente_url")
            i = r["id"].strip()
            if i in vistos:
                errores.append(f"id {i} duplicado en {vistos[i]} y en data/{cod}/")
            vistos[i] = f"data/{cod}/{cod}.csv"
            todas.append(r)
    return todas, errores

def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--check", action="store_true", help="solo validar, sin regenerar")
    args = ap.parse_args()

    catalogo = leer_catalogo()
    todas, errores = cargar_por_sector(catalogo)
    if errores:
        for e in errores: print(f"ERROR: {e}")
        sys.exit(1)
    todas.sort(key=lambda r: int(r["id"]))
    conteo = {}
    for r in todas: conteo[r["codigo_sector"]] = conteo.get(r["codigo_sector"], 0) + 1
    print(f"OK: {len(todas)} empresas/entidades en {len(catalogo)} sectores")
    for cod, nombre in catalogo:
        print(f"  {cod}  {conteo.get(cod,0):3d}  {nombre}")
    if args.check:
        return
    with open(DATA / "empresas_publicas_espana.csv", "w", newline="", encoding="utf-8") as fh:
        w = csv.DictWriter(fh, fieldnames=CAMPOS); w.writeheader()
        for r in todas: w.writerow({k: r.get(k, "") for k in CAMPOS})
    with open(DATA / "empresas_publicas_espana.json", "w", encoding="utf-8") as fh:
        json.dump([{k: (int(r[k]) if k == "id" else r.get(k, "")) for k in CAMPOS} for r in todas],
                  fh, ensure_ascii=False, indent=2)
    with open(DATA / "sectores.csv", "w", newline="", encoding="utf-8") as fh:
        w = csv.writer(fh); w.writerow(["codigo_sector", "sector", "carpeta", "fichero_csv", "num_entidades"])
        for cod, nombre in catalogo:
            w.writerow([cod, nombre, f"data/{cod}/", f"data/{cod}/{cod}.csv", conteo.get(cod, 0)])
    with open(DATA / "sectores.json", "w", encoding="utf-8") as fh:
        json.dump([{"codigo_sector": c, "sector": n, "carpeta": f"data/{c}/",
                    "fichero_csv": f"data/{c}/{c}.csv", "num_entidades": conteo.get(c, 0)}
                   for c, n in catalogo], fh, ensure_ascii=False, indent=2)
    print("Regenerado: data/empresas_publicas_espana.csv/.json y data/sectores.csv/.json")

if __name__ == "__main__":
    main()
