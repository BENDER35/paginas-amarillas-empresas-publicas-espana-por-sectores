# Sector `san` — Sanidad y servicios sociales

18 entidades públicas en este sector (ficheros `san.csv` y `san.json`).

Para verlas en el programa, teclea el código del sector en el buscador (p. ej. `san` en la ventana o en la consola interactiva) o usa `--sector san` en la consola:

```bash
java -jar paginas.jar --sector san --detalle
java -jar paginas.jar --buscar san
```

El consolidado de todos los sectores está en [`../empresas_publicas_espana.csv`](../empresas_publicas_espana.csv) y se regenera con `python3 tools/clasificar_por_sector.py`.
