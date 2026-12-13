# Sector `agr` — Agrario, agroalimentario y desarrollo rural

6 entidades públicas en este sector (ficheros `agr.csv` y `agr.json`).

Para verlas en el programa, teclea el código del sector en el buscador (p. ej. `agr` en la ventana o en la consola interactiva) o usa `--sector agr` en la consola:

```bash
java -jar paginas.jar --sector agr --detalle
java -jar paginas.jar --buscar agr
```

El consolidado de todos los sectores está en [`../empresas_publicas_espana.csv`](../empresas_publicas_espana.csv) y se regenera con `python3 tools/clasificar_por_sector.py`.
