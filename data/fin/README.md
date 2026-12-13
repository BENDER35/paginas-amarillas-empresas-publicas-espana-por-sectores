# Sector `fin` — Finanzas públicas, seguros y banca pública

6 entidades públicas en este sector (ficheros `fin.csv` y `fin.json`).

Para verlas en el programa, teclea el código del sector en el buscador (p. ej. `fin` en la ventana o en la consola interactiva) o usa `--sector fin` en la consola:

```bash
java -jar paginas.jar --sector fin --detalle
java -jar paginas.jar --buscar fin
```

El consolidado de todos los sectores está en [`../empresas_publicas_espana.csv`](../empresas_publicas_espana.csv) y se regenera con `python3 tools/clasificar_por_sector.py`.
