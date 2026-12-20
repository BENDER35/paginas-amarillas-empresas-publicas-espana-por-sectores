# Páginas Amarillas de las Empresas Públicas de España por Sectores

> Buscador de **datos de contacto** (teléfono, correo, dirección, web) y **personas de referencia** (titular, presidente/a, consejero/a delegado/a) de empresas públicas **de todos los sectores**, organizadas en **carpetas separadas por sector**.
>
> ✏️ **Teclea las iniciales del sector:** para el sector **agr**ario teclea **`agr`** (como habrás adivinado 😉), para energía `ene`, para sanidad `san`, para transporte `tra`… El código de 3 letras abre directamente la carpeta de ese sector: `data/agr/`, `data/ene/`, …
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores) ·
> 🦊 GitLab (espejo): [BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores) ·
> 📦 Release con ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores/releases/tag/v1.0.0)

📖 **Idiomas / Languages / Hizkuntzak / Idiomes:** [English](docs/README.en.md) · [Euskara](docs/README.eu.md) · [Asturianu (bable)](docs/README.ast.md)

🪜 **Guía didáctica:** [Español](docs/GUIA-DIDACTICA-es.md) · [English](docs/GUIA-DIDACTICA-en.md) · [Euskara](docs/GUIA-DIDACTICA-eu.md) · [Asturianu](docs/GUIA-DIDACTICA-ast.md) — pensada para aprender paso a paso, con ejemplos y ejercicios.

---

## ¿Qué es?

La misma idea que las «Páginas Amarillas de las Empresas Públicas de Madrid» (v1.0.0 de este proyecto hermano), pero **esta vez con empresas públicas de todos los sectores** y **en carpetas separadas por sector**:

- **130 entidades** en total: **38 empresas y entidades públicas estatales** (Grupo SEPI —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa…—, entidades públicas empresariales —Adif, Renfe, Puertos del Estado, ICO, Red.es…— y participaciones públicas significativas) más las **92 entidades públicas de Madrid** heredadas de la versión anterior, reclasificadas por sector.
- Cada entidad tiene su `codigo_sector` de **3 letras** y vive en su carpeta: p. ej. el Grupo TRAGSA está en [`data/agr/`](data/agr) porque `agr` son las iniciales de **agr**ario.
- Incluye, por entidad: nombre, código y nombre de sector, tipo jurídico, ámbito (Estatal / Comunidad de Madrid / Ayuntamiento de Madrid), sector de actividad, organismo de adscripción, dirección, teléfono, correo, web, **persona de referencia** cuando la ficha oficial la nombra, estado, URL de la fuente oficial y fecha de verificación. Cuando un dato no consta en la ficha, el programa lo indica y enlaza a la fuente.

### Los 14 sectores (teclea sus 3 iniciales)

| Código | Sector | Nº | Carpeta |
|---|---|---:|---|
| `agr` | Agrario, agroalimentario y desarrollo rural | 6 | [`data/agr/`](data/agr) |
| `agu` | Agua, medio ambiente y residuos | 7 | [`data/agu/`](data/agu) |
| `ene` | Energía, nuclear y minería | 8 | [`data/ene/`](data/ene) |
| `tra` | Transporte, logística e infraestructuras | 10 | [`data/tra/`](data/tra) |
| `san` | Sanidad y servicios sociales | 18 | [`data/san/`](data/san) |
| `edu` | Educación, ciencia e investigación | 23 | [`data/edu/`](data/edu) |
| `cul` | Cultura, turismo y deporte | 14 | [`data/cul/`](data/cul) |
| `com` | Comunicación y medios públicos | 6 | [`data/com/`](data/com) |
| `def` | Defensa e industria de defensa | 2 | [`data/def/`](data/def) |
| `dig` | Digitalización, telecomunicaciones y ciberseguridad | 8 | [`data/dig/`](data/dig) |
| `fin` | Finanzas públicas, seguros y banca pública | 6 | [`data/fin/`](data/fin) |
| `ind` | Industria, comercio y promoción empresarial | 4 | [`data/ind/`](data/ind) |
| `viv` | Vivienda, urbanismo y suelo | 14 | [`data/viv/`](data/viv) |
| `adm` | Administración general y servicios públicos transversales | 4 | [`data/adm/`](data/adm) |

Catálogo completo en [`data/sectores.csv`](data/sectores.csv) y en [`docs/SECTORES.md`](docs/SECTORES.md).

## Versiones

| Plataforma | Tecnología | Cómo se ejecuta |
|---|---|---|
| 🐧 **Linux** (también macOS/Windows) | **Java 17+** (Swing + consola, sin dependencias externas) | `java -jar paginas-amarillas-empresas-publicas-espana-por-sectores-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` único autónomo en la release) | Doble clic en `PaginasAmarillas-EmpresasPublicasPorSectores.exe` |
| Consola .NET (pruebas y automatización) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --sector agr` |

Ambas interfaces son **idénticas en funciones** y comparten la misma base de datos: [`data/empresas_publicas_espana.csv`](data/empresas_publicas_espana.csv) (y su versión JSON), generada desde las carpetas por sector.

## Uso rápido

### Teclear el sector: `agr`, `ene`, `san`…

Hay tres formas de abrir un sector tecleando sus iniciales, y todas equivalen:

1. **En la ventana gráfica**, escribe solo `agr` en «Texto a buscar» —o elige `agr — Agrario…` en el desplegable «Sector»— y verás las 6 entidades agrarias con su ficha.
2. **En consola**, `--sector agr` (acepta también el nombre completo o la etiqueta `agr — Agrario…`):
   ```bash
   java -jar paginas.jar --sector agr --detalle
   java -jar paginas.jar --sector ene
   java -jar paginas.jar --sectores          # lista los 14 sectores con su nº de entidades
   ```
3. **En la consola interactiva**, escribe `agr` a secas, `sector agr` o `sectores`.

Y, como siempre, puedes buscar por cualquier texto (sin importar acentos ni mayúsculas) y exportar a CSV/JSON —la exportación incluye la columna `codigo_sector`—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # varias palabras = todas deben coincidir
java -jar paginas.jar --persona "Jorge Rodrigo"         # buscar solo entre personas de referencia
java -jar paginas.jar --listar --tipo "Fundación" --sector edu --idioma eu
java -jar paginas.jar --datos data/agr --listar         # cargar directamente una carpeta de sector
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test                       # pruebas automáticas
java -jar paginas.jar --cli                             # consola interactiva: buscar <texto> | agr | sector agr | sectores | listar | salir
```
En .NET los comandos son los mismos (`PaginasAmarillas.Cli --sector agr`).

🌍 La interfaz está en **español, inglés, euskera y asturiano (bable)** (`--idioma es|en|eu|ast` o el selector de la ventana).

## Datos y cómo actualizarlos

- **Ámbito estatal:** fichas oficiales de [SEPI](https://www.sepi.es/es/sectores/empresas) (empresas del grupo y participaciones) y webs oficiales de cada entidad (Adif, Renfe, ICO, Aena…), verificadas el **2026-12-13**. Se incluyen sociedades mercantiles estatales, entidades públicas empresariales y participaciones públicas significativas (marcadas como tales en el campo «tipo», p. ej. Indra o Redeia); no se listan participaciones testimoniales ni administraciones autonómicas/locales distintas de Madrid.
- **Ámbito Madrid:** las 92 entidades de la versión anterior, extraídas del [Portal de Transparencia de la Comunidad de Madrid (Sector Público Autonómico, Ley de Presupuestos 2026)](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) y verificadas el 2026-12-11, reclasificadas ahora por sector.
- **Añadir o corregir una entidad:** edítala en el CSV de su sector (`data/<cod>/<cod>.csv`, respetando el `codigo_sector` de la carpeta) y regenera el consolidado:
  ```bash
  python3 tools/clasificar_por_sector.py           # valida todas las carpetas y regenera data/empresas_publicas_espana.csv/.json
  python3 tools/clasificar_por_sector.py --check   # solo validar (también x CI)
  ```
- ⚠️ Los cargos y teléfonos cambian: **verifica siempre el dato en la web/fuente oficial enlazada** antes de un uso profesional o jurídico. Las personas citadas son responsables públicos según su ficha oficial a la fecha indicada.

## Compilar desde el código

```bash
# Java (Linux)
cd java && mvn package        # genera target/*-jar-with-dependencies.jar y ejecuta los tests JUnit 5

# .NET (Windows) — sin dependencias más allá del SDK de .NET 10
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasPorSectores.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Estructura del proyecto

```
├── data/                     # Base de datos POR SECTORES — única fuente, compartida
│   ├── sectores.csv          # Catálogo: código (3 letras) -> sector -> carpeta
│   ├── agr/  agu/  …         # Una carpeta por sector, con su <cod>.csv y <cod>.json (+ README)
│   └── empresas_publicas_espana.csv/.json   # Consolidado generado (no editar a mano)
├── java/                     # Versión Java/Linux (Swing + consola, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Lógica común: modelo, buscador por sector, CSV, idiomas, pruebas
│   ├── PaginasAmarillas.Windows/ # Ventana para Windows (WinForms)
│   └── PaginasAmarillas.Cli/     # Consola .NET (misma lógica; permite probar en cualquier SO)
├── tools/                    # clasificar_por_sector.py: valida carpetas y regenera el consolidado
├── scripts/                  # Compilación de la release en ZIP
└── docs/                     # README y guía didáctica en es/en/eu/ast, catálogo de sectores y espejo GitHub↔GitLab
```

## Pruebas

Ambas versiones incluyen `--self-test` (carga de datos, que `agr` a secas filtra el sector agrario, búsquedas con/sin acentos, multi-palabra, por persona, filtros por sector/tipo/ámbito y exportación CSV/JSON con código de sector e idiomas). La versión Java además tiene tests JUnit 5 (`mvn test`). En GitHub Actions y GitLab CI se recompilan ambas versiones en cada push.

## Espejo GitHub ↔ GitLab

El repositorio vive en GitHub y se **espeja automáticamente en GitLab en ambas direcciones** (push a GitHub → GitLab al instante; GitLab → GitHub con un espejo programado cada 10 minutos en GitHub Actions, verificado en ambas direcciones el 2026-12-13, más el job de CI de respaldo). Detalles y rotación de tokens en [`docs/MIRROR.md`](docs/MIRROR.md).

## Licencia y datos

Código bajo licencia **MIT** (ver [`LICENSE`](LICENSE)). Los datos proceden de portales oficiales (SEPI, ministerios, Portal de Transparencia de la Comunidad de Madrid y webs públicas de las entidades); úsalos verificando la fuente enlazada en la ficha de cada empresa.

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
