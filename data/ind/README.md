# Sector `ind` — Industria, comercio y promoción empresarial

4 entidades públicas en este sector (ficheros `ind.csv` y `ind.json`).

Para verlas en el programa, teclea el código del sector en el buscador (p. ej. `ind` en la ventana o en la consola interactiva) o usa `--sector ind` en la consola:

```bash
java -jar paginas.jar --sector ind --detalle
java -jar paginas.jar --buscar ind
```

El consolidado de todos los sectores está en [`../empresas_publicas_espana.csv`](../empresas_publicas_espana.csv) y se regenera con `python3 tools/clasificar_por_sector.py`.
