# Sector `viv` — Vivienda, urbanismo y suelo

14 entidades públicas en este sector (ficheros `viv.csv` y `viv.json`).

Para verlas en el programa, teclea el código del sector en el buscador (p. ej. `viv` en la ventana o en la consola interactiva) o usa `--sector viv` en la consola:

```bash
java -jar paginas.jar --sector viv --detalle
java -jar paginas.jar --buscar viv
```

El consolidado de todos los sectores está en [`../empresas_publicas_espana.csv`](../empresas_publicas_espana.csv) y se regenera con `python3 tools/clasificar_por_sector.py`.
