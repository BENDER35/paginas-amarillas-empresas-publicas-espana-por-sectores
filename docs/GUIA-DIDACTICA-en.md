# Teaching guide — Yellow Pages of Spain's Public Companies by Sector

*Learn to use the program step by step, understand what a public company is, and practise with real examples. Also in [Español](GUIA-DIDACTICA-es.md) · [Euskara](GUIA-DIDACTICA-eu.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md).*

---

## 1. What is a public company?

A **public company** provides a service of general interest (transport, water, housing…) and its capital or supervision belongs to a public administration. In this version there are **three scopes**:

- the **State** (SEPI and its group —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa…—, public business bodies such as Adif, Renfe, Puertos del Estado or ICO, and significant public shareholdings such as Indra or Redeia),
- the **Community of Madrid** (Metro, Canal de Isabel II, hospitals, public universities…) and
- the **Madrid City Council** (EMT buses, EMVS housing, Mercamadrid, IFEMA…).

They come in several legal forms, which this program distinguishes:

| Type | Example | Key idea |
|---|---|---|
| State/public company (PLC/SA) | Correos; Metro de Madrid, S.A.; Canal de Isabel II, S.A. | A company like any other, but publicly owned |
| Significant public shareholding | Indra (SEPI 27.99%), Redeia (20%) | The State does not fully control it, but holds a relevant stake |
| Public body / Agency | Servicio Madrileño de Salud; Agencia de Ciberseguridad | A body with its own legal personality serving a department |
| Consortium | Consorcio Urbanístico Ciudad Universitaria | Several administrations cooperate on a project (e.g. urban development) |
| Public foundation | Fundación IMDEA Energía; Fundación Canal | Assets dedicated to a purpose of general interest |
| Public university | Universidad Complutense; Universidad Politécnica | Teaching and research with public funding |

## 2. What data does the program store?

For each of the **130 entities** (State scope: official SEPI records and each body's official website, verified 2026-12-13; Madrid scope: Transparency Portal, verified 2026-12-11):

- **Name** and 3-letter **sector code** (`agr`, `ene`…), plus **sector of activity**.
- **Type**, **scope** (State / Community of Madrid / Madrid City Council) and **parent body** (ministry, regional department or body it belongs to).
- **Contact details**: address, phone, email and website —when the official record publishes them—.
- **Reference person**: the holder/responsible person, president or managing director named in the official record. If none is listed, you will see “Consultar organigrama oficial” (check the official organigram) and the source link.
- **Status** (active or being wound up), **official source** (URL) and **verification date**.

> 💡 Think of each entity as a **business card** in a drawer labelled by sector (`agr`, `ene`…). Searching is finding the right card; typing `agr` opens the agrarian drawer directly.

## Sectors: type their initials

Data live in **separate folders per sector**, and each sector opens by typing its **3-letter code**: for the **agr**arian sector type **`agr`** (as you surely guessed 😉), for energy `ene`, for health `san`, for transport `tra`…

| Code | Sector | Its data |
|---|---|---|
| `agr` | Agriculture, agri-food and rural development | `data/agr/agr.csv` |
| `agu` | Water, environment and waste | `data/agu/agu.csv` |
| `ene` | Energy, nuclear and mining | `data/ene/ene.csv` |
| `tra` | Transport, logistics and infrastructure | `data/tra/tra.csv` |
| `san` | Health and social services | `data/san/san.csv` |
| `edu` | Education, science and research | `data/edu/edu.csv` |
| `cul` | Culture, tourism and sport | `data/cul/cul.csv` |
| `com` | Communication and public media | `data/com/com.csv` |
| `def` | Defence and defence industry | `data/def/def.csv` |
| `dig` | Digitalisation, telecommunications and cybersecurity | `data/dig/dig.csv` |
| `fin` | Public finance, insurance and public banking | `data/fin/fin.csv` |
| `ind` | Industry, trade and business promotion | `data/ind/ind.csv` |
| `viv` | Housing, urban planning and land | `data/viv/viv.csv` |
| `adm` | General administration and cross-cutting public services | `data/adm/adm.csv` |

Full catalogue in `data/sectores.csv` and [`SECTORES.md`](SECTORES.md). Three equivalent ways to open a sector: (1) type just `agr` in the window's search box — or pick `agr — Agrario…` in the “Sector” dropdown; (2) `--sector agr` in the console (the full name also works); (3) bare `agr`, `sector agr` or `sectores` in the interactive console.

> 💡 Typing **only the code** (`agr`, `ene`, `san`) anywhere filters by that sector. `agr agua` is no longer “just a code”: it searches words in every field.

## 3. First run

### On Linux (Java)
You need Java 17 or newer (`java -version` to check). From the folder where you unzipped the release:
```bash
java -jar paginas-amarillas-empresas-publicas-espana-por-sectores-1.0.0-jar-with-dependencies.jar
```
A window opens. With no arguments the program always opens the graphical window.

### On Windows (.NET)
64-bit Windows 10/11; nothing else to install: double-click `PaginasAmarillas-EmpresasPublicasPorSectores.exe` (the release's all-in-one self-contained build).

## 4. Searching step by step (graphical window)

1. **Type a word** in “Text to search”: `metro`, `agua`, `vivien`, `IMDEA`… — or just a sector code: `agr`, `ene`, `san`, `tra`…
   - Accents and capitals don't matter: `television` finds “Radio Televisión Madrid”.
   - With several words (`canal agua`) **all** of them must appear (in any field).
2. **Filter** with the “Sector”, “Type” and “Scope” dropdowns (e.g. Sector = *agr — Agrario*, Type = *Fundación*).
3. **Click a company** in the list: below you will see its full card — phone, email, reference person, official source, verification date.
4. **Export…** saves the visible list as a CSV or JSON file for a spreadsheet.

Guided examples: 🔎 `agr` → the 6 agrarian entities (Grupo TRAGSA, Grupo MERCASA, SAECA, CETARSA and two Madrid ones). 🔎 `ene` → ENUSA, ENSA, HUNOSA, ENRESA, Redeia, MAYASA and two Madrid energy bodies. 🔎 `metro` → Metro de Madrid, S.A. (91 379 88 00). 🔎 `canal agua` → Canal de Isabel II (public body and company), Canal Extensia, Canal Gestión Lanzarote, Fundación Canal. 🔎 `91545` → every entity whose phone starts with that prefix. 🔎 Type = *Universidad pública* → the six Madrid public universities.

## 5. Searching from the console

```bash
java -jar paginas.jar --sector agr --detalle            # the agrarian sector, full cards
java -jar paginas.jar --sector ene                    # the energy sector
java -jar paginas.jar --sectores                      # the 14 sectors and their counts
java -jar paginas.jar --buscar agr                    # bare `agr` = agrarian sector
java -jar paginas.jar --buscar "canal agua" --detalle   # all words must match, full cards
java -jar paginas.jar --persona "Jorge Rodrigo"         # reference persons only
java -jar paginas.jar --listar --tipo "Fundación" --sector edu  # list, filtered by type and sector
java -jar paginas.jar --datos data/agr --listar       # load a sector folder directly
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                             # interactive console: agr | sector agr | sectores | buscar/listar/ayuda/salir
java -jar paginas.jar --ayuda                           # all options
```
The .NET console (`PaginasAmarillas.Cli`) accepts exactly the same options and shares the logic of the Windows window; it is handy for tests and automation.

## 6. Changing the language

The interface exists in **four languages**. In the window use the “Language” selector; in the console: `--idioma es|en|eu|ast` (Spanish, English, Basque, Asturian/bable).

## 7. Reading a company card

Example (Grupo TRAGSA, sector `agr`): Sector code `agr — rural development…` · Type = state company (SEPI Group) · Scope = State · Parent body SEPI · Phone 91 396 34 00 · Email informacion@tragsa.es · Reference person as named in the official record · **Official source**: link to its SEPI record — **always check that source** to confirm the data is still current.

## 8. Privacy and good practice

- Named people are **public officials** (holders/senior officers) from public official records: no personal phones or emails are included.
- The data are a **snapshot** (State: 2026-12-13; Madrid: 2026-12-11). Roles and phone numbers change: verify at the linked source before using a detail for official procedures, procurement or mailings.
- The program works **offline**: searching, filtering and exporting happen on your computer. Only updating the data uses the internet.

## 9. For the curious: building and self-checks

```bash
java -jar paginas.jar --self-test     # 15 automatic checks (Java version)
PaginasAmarillas.Cli --self-test      # the same 10 checks (.NET)
cd java && mvn test                   # JUnit 5 tests
```
If something fails, the exit code is non-zero and the message explains what happened (e.g. a missing data file suggests `--datos <path>` or the `PAGINAS_AMARILLAS_DATOS` variable).

## 10. Updating the data

Each sector lives in its own folder `data/<cod>/<cod>.csv`. To **add or fix** an entity, edit it in its sector CSV (keeping the folder's `codigo_sector`) and regenerate the consolidated file:

```bash
python3 tools/clasificar_por_sector.py           # validates every folder and regenerates data/empresas_publicas_espana.csv/.json
python3 tools/clasificar_por_sector.py --check   # validate only (CI does this too)
```

Both applications (Java and .NET) read **that same consolidated file**, so one refresh serves both. And if you delete the consolidated file, both programs fall back to reading the per-sector folders directly (`data/agr/agr.csv`, …).

## 11. Suggested exercises

1. Type just `agr` in the search box. How many agrarian entities are there? Which are State and which are Madrid?
2. Type `tra` and find “Adif” and “Metro de Madrid”. What scope does each have?
3. Find the phone numbers of Metro de Madrid and EMT. Which scope and sector is each?
2. Search `IMDEA` and list the institutes that appear. What type of entities are they?
3. Search by person: which companies have Jorge Rodrigo Domínguez as holder/president in their record?
4. Export all foundations in sector `edu` to CSV (`--sector edu --tipo Fundación --exportar fundaciones_edu.csv`) and open it in a spreadsheet.
5. Switch the interface to Basque or Asturian and repeat the `agr` search. Same results? (Yes: data do not change, only the interface; the `agr` code works in every language.)
6. Build the Java version from source (`cd java && mvn package`) and run `--self-test` on your own JAR.

## 12. Where everything lives

| Folder | Contents |
|---|---|
| `data/<cod>/` | Data by sector — one folder per sector with its CSV and JSON |
| `data/sectores.csv` | Catalogue code → sector → folder |
| `data/empresas_publicas_espana.csv` | Generated consolidated file (do not edit by hand) |
| `java/` | Linux program (Java/Swing + console) |
| `dotnet/PaginasAmarillas.Windows/` | Windows program (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Shared logic (search, languages, tests) |
| `dotnet/PaginasAmarillas.Cli/` | .NET console (handy for testing) |
| `tools/clasificar_por_sector.py` | Validates the sector folders and regenerates the consolidated file |
| `docs/` | This guide and the four READMEs |

Happy sector searching! 🟡 — type `agr` and start.
