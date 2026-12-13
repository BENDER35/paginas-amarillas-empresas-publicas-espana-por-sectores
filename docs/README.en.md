# Yellow Pages of Spain's Public Companies by Sector

> Search contact details (phone, email, address, website) and reference people (head, president, managing director) of public companies **in every sector**, organised in **separate folders by sector**.
>
> ✏️ **Type the sector's initials:** for the **agr**arian sector type **`agr`** (as you surely guessed 😉), for energy `ene`, for health `san`, for transport `tra`… The 3-letter code opens that sector's folder directly: `data/agr/`, `data/ene/`, …
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores) · 🦊 GitLab mirror: [BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores) · 📦 Release ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [Euskara](README.eu.md) · [Asturianu (bable)](README.ast.md) — 🪜 Teaching guide: [English](GUIA-DIDACTICA-en.md)

## What is it?

The same idea as the “Yellow Pages of Madrid's Public Companies”, but **this time with public companies from every sector**, in **separate folders per sector**:

- **130 entities** in total: **38 state public companies and bodies** (SEPI Group —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa…—, public business entities —Adif, Renfe, Puertos del Estado, ICO, Red.es…— and significant public shareholdings) plus the **92 Madrid public entities** inherited from the previous version, now classified by sector.
- Every entity has a **3-letter `codigo_sector`** and lives in its own folder: e.g. Grupo TRAGSA is in [`data/agr/`](../data/agr) because `agr` are the initials of **agr**arian.
- For each entity: name, sector code and name, legal type, scope (State / Community of Madrid / Madrid City Council), sector of activity, parent body, address, phone, email, website, **reference person** where the official record names one, status, official source URL and verification date. When a field is not in the official record, the program says so and links to the source.

### The 14 sectors (type their 3 initials)

| Code | Sector | Nº | Folder |
|---|---|---:|---|
| `agr` | Agriculture, agri-food and rural development | 6 | [`data/agr/`](../data/agr) |
| `agu` | Water, environment and waste | 7 | [`data/agu/`](../data/agu) |
| `ene` | Energy, nuclear and mining | 8 | [`data/ene/`](../data/ene) |
| `tra` | Transport, logistics and infrastructure | 10 | [`data/tra/`](../data/tra) |
| `san` | Health and social services | 18 | [`data/san/`](../data/san) |
| `edu` | Education, science and research | 23 | [`data/edu/`](../data/edu) |
| `cul` | Culture, tourism and sport | 14 | [`data/cul/`](../data/cul) |
| `com` | Communication and public media | 6 | [`data/com/`](../data/com) |
| `def` | Defence and defence industry | 2 | [`data/def/`](../data/def) |
| `dig` | Digitalisation, telecommunications and cybersecurity | 8 | [`data/dig/`](../data/dig) |
| `fin` | Public finance, insurance and public banking | 6 | [`data/fin/`](../data/fin) |
| `ind` | Industry, trade and business promotion | 4 | [`data/ind/`](../data/ind) |
| `viv` | Housing, urban planning and land | 14 | [`data/viv/`](../data/viv) |
| `adm` | General administration and cross-cutting public services | 4 | [`data/adm/`](../data/adm) |

Full catalogue in [`../data/sectores.csv`](../data/sectores.csv) and [`SECTORES.md`](SECTORES.md).

## Versions

| Platform | Technology | How to run |
|---|---|---|
| 🐧 **Linux** (also macOS/Windows) | **Java 17+** (Swing + console, no external dependencies) | `java -jar paginas-amarillas-empresas-publicas-espana-por-sectores-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (single self-contained `.exe` in the release) | Double-click `PaginasAmarillas-EmpresasPublicasPorSectores.exe` |
| .NET console (tests/automation) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --sector agr` |

Both share the same database: [`../data/empresas_publicas_espana.csv`](../data/empresas_publicas_espana.csv) (plus JSON), generated from the per-sector folders.

## Quick use

### Type the sector: `agr`, `ene`, `san`…

Three equivalent ways to open a sector by typing its initials:

1. **In the graphical window**, type just `agr` in “Text to search” —or pick `agr — Agrario…` in the “Sector” dropdown— and you will see the 6 agrarian entities with their cards.
2. **In the console**, `--sector agr` (full name or the `agr — Agrario…` label also work):
   ```bash
   java -jar paginas.jar --sector agr --detalle
   java -jar paginas.jar --sector ene
   java -jar paginas.jar --sectores          # list the 14 sectors with their counts
   ```
3. **In the interactive console**, type bare `agr`, `sector agr` or `sectores`.

And as always you can search any text (accents and case do not matter) and export to CSV/JSON —the export includes the `codigo_sector` column—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --sector edu --idioma en
java -jar paginas.jar --datos data/agr --listar     # load a sector folder directly
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test
java -jar paginas.jar --cli                          # interactive: search <text> | agr | sector agr | sectors | list | quit
```
The .NET console uses the same options.

🌍 Interface in **Spanish, English, Basque (euskera) and Asturian (bable)** (`--idioma es|en|eu|ast` or the window's selector).

## Data and how to refresh it

- **State scope:** official records from [SEPI](https://www.sepi.es/es/sectores/empresas) (group companies and shareholdings) and each entity's official website (Adif, Renfe, ICO, Aena…), verified on **2026-12-13**. State companies, public business entities and significant public shareholdings are included (marked as such in the “type” field, e.g. Indra or Redeia); token shareholdings and other regions' administrations are not listed.
- **Madrid scope:** the 92 entities from the previous version, extracted from the [Transparency Portal of the Community of Madrid](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) and verified on 2026-12-11, now classified by sector.
- **Add or fix an entity:** edit it in its sector CSV (`data/<cod>/<cod>.csv`, keeping the folder's `codigo_sector`) and regenerate the consolidated file:
  ```bash
  python3 tools/clasificar_por_sector.py           # validates every folder and regenerates data/empresas_publicas_espana.csv/.json
  python3 tools/clasificar_por_sector.py --check   # validate only (also in CI)
  ```
- ⚠️ Roles and phone numbers change: **always verify the data at the official source linked in each card** before professional or legal use.

## Building

```bash
cd java && mvn package                                   # Java 17+, runs JUnit 5 tests
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasPorSectores.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Project structure

```
├── data/                     # Database BY SECTOR — single shared source
│   ├── sectores.csv          # Catalogue: code (3 letters) -> sector -> folder
│   ├── agr/  agu/  …         # One folder per sector, with its <cod>.csv and <cod>.json (+ README)
│   └── empresas_publicas_espana.csv/.json   # Generated consolidated file (do not edit by hand)
├── java/                     # Java/Linux version (Swing + console, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Shared logic: model, sector search, CSV, languages, tests
│   ├── PaginasAmarillas.Windows/ # Windows window (WinForms)
│   └── PaginasAmarillas.Cli/     # .NET console (same logic; testable on any OS)
├── tools/                    # clasificar_por_sector.py: validates folders and regenerates the consolidated file
├── scripts/                  # Release ZIP builder
└── docs/                     # README and teaching guide in es/en/eu/ast, sector catalogue and GitHub↔GitLab mirror
```

## Tests and mirror

Both versions include `--self-test` (data loading, bare `agr` filtering the agrarian sector, searches with/without accents, multi-word, by person, sector/type/scope filters, and CSV/JSON export with sector code and languages). The Java version also has JUnit 5 tests (`mvn test`). On GitHub Actions and GitLab CI both versions are rebuilt on every push.

The repository lives on GitHub and is **automatically mirrored to GitLab in both directions** (push to GitHub → GitLab instantly; GitLab → GitHub via a scheduled mirror every 10 minutes in GitHub Actions, verified both ways on 2026-12-13, plus a CI backup job). Details and token rotation in [`MIRROR.md`](MIRROR.md).

## Licence and data

Code under the **MIT** licence (see [`../LICENSE`](../LICENSE)). Data come from official portals (SEPI, ministries, Transparency Portal of the Community of Madrid and the entities' public websites); use them verifying the source linked in each card. See the legal notice in the [Spanish README](../README.md#aviso-legal).

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
