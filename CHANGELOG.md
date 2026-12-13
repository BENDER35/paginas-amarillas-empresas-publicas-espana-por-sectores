# Registro de cambios

## [1.0.0] - 2026-12-13

Primera versión pública de esta edición «por sectores», construida sobre la estructura del proyecto hermano «Páginas Amarillas de las Empresas Públicas de Madrid».

- Base de datos de **130 empresas y entidades públicas de todos los sectores**, en **carpetas separadas por sector** (`data/agr/`, `data/ene/`, `data/san/`…), una por cada código de 3 letras:
  - **38 entidades estatales** nuevas (Grupo SEPI —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa, EFE, SEPIDES…—, entidades públicas empresariales —Adif, Adif Alta Velocidad, Renfe-Operadora, Puertos del Estado, ICO, Red.es, FNMT…—, y participaciones públicas significativas —Indra, Redeia, Hispasat, EPICOM— marcadas como tales en el campo «tipo»), verificadas el 2026-12-13 en fichas oficiales de SEPI y webs de cada entidad.
  - Las **92 entidades de Madrid** heredadas de la versión anterior, reclasificadas por sector (verificadas el 2026-12-11).
- **Búsqueda por sector tecleando sus iniciales**: escribir solo `agr` (agrario), `ene` (energía), `san` (sanidad), `tra` (transporte)… en el buscador filtra por ese sector; también `--sector agr`, `--sectores`, el comando interactivo `sector agr`, el desplegable «Sector» de la ventana y la carga directa de una carpeta (`--datos data/agr`). Nuevo campo `codigo_sector` en CSV/JSON (y `organismo_adscripcion` en lugar de `consejeria_adscripcion`, con compatibilidad de lectura v1).
- Catálogo de 14 sectores en `data/sectores.csv` (+ JSON) y en [`docs/SECTORES.md`](docs/SECTORES.md); herramienta `tools/clasificar_por_sector.py` que valida todas las carpetas y regenera el consolidado `data/empresas_publicas_espana.csv/.json`.
- **Versión Java/Linux** (Swing + consola, Maven, Java 17+, sin dependencias externas en tiempo de ejecución) con tests JUnit 5 y `--self-test`.
- **Versión Windows .NET** (WinForms, núcleo compartido en `PaginasAmarillas.Core`, CLI .NET con `--self-test`) y publicación autocontenida para `win-x64`.
- Interfaz en **español, inglés, euskera y asturiano (bable)** en ambas versiones.
- Búsqueda insensible a acentos/mayúsculas, multi-palabra, por persona de referencia, filtros por sector/tipo/ámbito y exportación CSV/JSON con código de sector.
- README y guía didáctica en los cuatro idiomas.
- Espejo automático y bidireccional GitHub ↔ GitLab (ver `docs/MIRROR.md`) y Release con ZIP que contiene ejecutables de ambas plataformas, código fuente, datos y documentación.
