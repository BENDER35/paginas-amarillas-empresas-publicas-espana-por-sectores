# Sector `adm` — Administración general y servicios públicos transversales

4 entidades públicas en este sector (ficheros `adm.csv` y `adm.json`).

Para verlas en el programa, teclea el código del sector en el buscador (p. ej. `adm` en la ventana o en la consola interactiva) o usa `--sector adm` en la consola:

```bash
java -jar paginas.jar --sector adm --detalle
java -jar paginas.jar --buscar adm
```

El consolidado de todos los sectores está en [`../empresas_publicas_espana.csv`](../empresas_publicas_espana.csv) y se regenera con `python3 tools/clasificar_por_sector.py`.
