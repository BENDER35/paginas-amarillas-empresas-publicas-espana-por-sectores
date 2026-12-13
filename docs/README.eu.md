# Espainiako Enpresa Publikoen Orrialde Horiak Sektoreka

> Sektore guztietako enpresa publikoen **harremanetarako datuak** (telefonoa, posta elektronikoa, helbidea, webgunea) eta **erreferentziazko pertsonak** (titularra, presidentea, kontseilari delegatua) bilatzeko tresna, **sektoreka bereizitako karpetetan** antolatuta.
>
> ✏️ **Idatzi sektorearen hasierakoak:** nekazaritza-sektorea (**agr**)arentzat idatzi **`agr`** (asmatu duzun bezala 😉), energiarentzat `ene`, osasunarentzat `san`, garraiorentzat `tra`… Hiru hizkiko kodeak zuzenean irekitzen du sektore horretako karpeta: `data/agr/`, `data/ene/`, …
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores) · 🦊 GitLab (ispilua): [BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores) · 📦 ZIP releasea: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [English](README.en.md) · [Asturianu (bable)](README.ast.md) — 🪜 Irakaskuntza-gida: [Euskara](GUIA-DIDACTICA-eu.md)

## Zer da?

Madrilgo enpresa publikoen «Orrialde Hori»en ideia bera, baina **oraingoan sektore guztietako enpresa publikoekin** eta **sektoreka bereizitako karpetetan**:

- Guztira **130 entitate**: **38 estatuko enpresa eta entitate publiko** (SEPI taldea —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa…—, enpresa-entitate publikoak —Adif, Renfe, Puertos del Estado, ICO, Red.es…— eta partaidetza publiko esanguratsuak) gehi aurreko bertsioko **92 Madrilgo entitate publiko**, orain sektoreka sailkatuta.
- Entitate bakoitzak **3 hizkiko `codigo_sector`** bat du eta bere karpetan bizi da: adibidez, Grupo TRAGSA [`data/agr/`](../data/agr) karpetan dago, `agr` **agr**arioaren (nekazaritzaren) inizialak direlako.
- Entitate bakoitzarentzat: izena, sektore-kodea eta izena, forma juridikoa, eremua (Estatukoa / Madrilgo Erkidegokoa / Madrilgo Udalaren), jarduera-sektorea, atxikipen-erakundea, helbidea, telefonoa, posta elektronikoa, webgunea, **erreferentziazko pertsona** fitxa ofizialak izendatzen duenean, egoera, iturri ofizialaren URLa eta egiaztapen-data. Daturen bat fitxa ofizialean agertzen ez bada, programak adierazten du eta iturrirantz estekatzen du.

### 14 sektoreak (idatzi haien 3 inizialak)

| Kodea | Sektorea | Kop. | Karpeta |
|---|---|---:|---|
| `agr` | Nekazaritza, nekazaritzako elikagaigintza eta landa-garapena | 6 | [`data/agr/`](../data/agr) |
| `agu` | Ura, ingurumena eta hondakinak | 7 | [`data/agu/`](../data/agu) |
| `ene` | Energia, nuklearra eta meatzaritza | 8 | [`data/ene/`](../data/ene) |
| `tra` | Garraioa, logistika eta azpiegiturak | 10 | [`data/tra/`](../data/tra) |
| `san` | Osasuna eta gizarte-zerbitzuak | 18 | [`data/san/`](../data/san) |
| `edu` | Hezkuntza, zientzia eta ikerketa | 23 | [`data/edu/`](../data/edu) |
| `cul` | Kultura, turismoa eta kirola | 14 | [`data/cul/`](../data/cul) |
| `com` | Komunikazioa eta komunikabide publikoak | 6 | [`data/com/`](../data/com) |
| `def` | Defentsa eta defentsa-industria | 2 | [`data/def/`](../data/def) |
| `dig` | Digitalizazioa, telekomunikazioak eta zibersegurtasuna | 8 | [`data/dig/`](../data/dig) |
| `fin` | Finantza publikoak, aseguruak eta banku publikoa | 6 | [`data/fin/`](../data/fin) |
| `ind` | Industria, merkataritza eta enpresa-sustapena | 4 | [`data/ind/`](../data/ind) |
| `viv` | Etxebizitza, hirigintza eta lurzorua | 14 | [`data/viv/`](../data/viv) |
| `adm` | Administrazio orokorra eta zeharkako zerbitzu publikoak | 4 | [`data/adm/`](../data/adm) |

Katalogo osoa [`../data/sectores.csv`](../data/sectores.csv) fitxategian eta [`SECTORES.md`](SECTORES.md) dokumentuan.

## Bertsioak

| Plataforma | Teknologia | Nola exekutatu |
|---|---|---|
| 🐧 **Linux** (macOS/Windows ere) | **Java 17+** (Swing + kontsola, kanpoko mendekotasunik gabe) | `java -jar paginas-amarillas-empresas-publicas-espana-por-sectores-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (releaseko `.exe` bakarra, beregain) | Saguaren bikoiztu klik `PaginasAmarillas-EmpresasPublicasPorSectores.exe` fitxategian |
| .NET kontsola (probak eta automatizazioa) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --sector agr` |

Bi interfazeak **funtzioetan berdinak** dira eta datu-base bera partekatzen dute: [`../data/empresas_publicas_espana.csv`](../data/empresas_publicas_espana.csv) (eta JSON bertsioa), sektoreka karpetetatik sortua.

## Erabilera azkarra

### Idatzi sektorea: `agr`, `ene`, `san`…

Sektore bat haren inizialak idatziz irekitzeko hiru modu baliokide daude:

1. **Leiho grafikoan**, idatzi `agr` bakarrik «Bilatu beharreko testua» eremuan —edo aukeratu `agr — Agrario…` «Sektorea» goitibeherakoan— eta nekazaritzako 6 entitateak ikusiko dituzu haien fitxekin.
2. **Kontsolan**, `--sector agr` (izen osoak edo `agr — Agrario…` etiketak ere balio dute):
   ```bash
   java -jar paginas.jar --sector agr --detalle
   java -jar paginas.jar --sector ene
   java -jar paginas.jar --sectores          # 14 sektoreak eta bakoitzak zenbat entitate duen zerrendatzen du
   ```
3. **Kontsola interaktiboan**, idatzi `agr` bakarrik, `sector agr` edo `sectores`.

Eta, beti bezala, edozein testu bilatu dezakezu (azentuak eta maiuskulak ez dira axola) eta CSV/JSONra esportatu —esportazioak `codigo_sector` zutabea dakar—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --sector edu --idioma eu
java -jar paginas.jar --datos data/agr --listar     # zuzenean sektore-karpeta bat kargatzen du
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test
java -jar paginas.jar --cli                          # kontsola interaktiboa: bilatu <testua> | agr | sector agr | sektoreak | zerrendatu | irten
```
.NET kontsolak aukera berdinak erabiltzen ditu.

🌍 Interfazea **gaztelaniaz, ingelesez, euskaraz eta asturieraz** dago (`--idioma es|en|eu|ast` edo leihoaren hautatzailea).

## Datuak eta nola eguneratu

- **Estatu-eremua:** [SEPI](https://www.sepi.es/es/sectores/empresas)ren fitxa ofizialak (taldeko enpresak eta partaidetzak) eta entitate bakoitzaren webgune ofiziala (Adif, Renfe, ICO, Aena…), **2026-12-13**an egiaztatuta. Sozietate estatalak, enpresa-entitate publikoak eta partaidetza publiko esanguratsuak sartzen dira («mota» eremuan horrela markatuta, adib. Indra edo Redeia); ez dira partaidetza testimonialak ezta Madrildik kanpoko administrazio autonomiko/lokalak ere.
- **Madril-eremua:** aurreko bertsioko 92 entitateak, [Madrilgo Erkidegoko Gardentasun Ataritik](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) aterata eta 2026-12-11n egiaztatuta, orain sektoreka sailkatuta.
- **Entitate bat gehitzeko edo zuzentzeko:** editatu haren sektoreko CSVan (`data/<cod>/<cod>.csv`, karpetaren `codigo_sector` errespetatuta) eta birsortu bateratua:
  ```bash
  python3 tools/clasificar_por_sector.py           # karpeta guztiak balioztatzen ditu eta data/empresas_publicas_espana.csv/.json birsortzen du
  python3 tools/clasificar_por_sector.py --check   # soilik balioztatzea (CIan ere)
  ```
- ⚠️ Karguak eta telefonoak aldatzen dira: **egiaztatu beti datua fitxa bakoitzean estekatutako iturri ofizialean** erabilera profesional edo juridikoa egin aurretik.

## Kodea konpilatzea

```bash
cd java && mvn package                                   # Java 17+, JUnit 5 probak exekutatzen ditu
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasPorSectores.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Proiektuaren egitura

```
├── data/                     # Datu-basea SEKToreka — jatorri bakarra, partekatua
│   ├── sectores.csv          # Katalogoa: kodea (3 letra) -> sektorea -> karpeta
│   ├── agr/  agu/  …         # Sektore bakoitzeko karpeta bat, bere <cod>.csv eta <cod>.json fitxategiekin (+ README)
│   └── empresas_publicas_espana.csv/.json   # Bateratu sortua (ez editatu eskuz)
├── java/                     # Java/Linux bertsioa (Swing + kontsola, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Logika partekatua: eredua, sektoreka bilaketa, CSV, hizkuntzak, probak
│   ├── PaginasAmarillas.Windows/ # Windows leihoa (WinForms)
│   └── PaginasAmarillas.Cli/     # .NET kontsola (logika bera; edozein sistematan probagarria)
├── tools/                    # clasificar_por_sector.py: karpetak balioztatzen ditu eta bateratua birsortzen du
├── scripts/                  # Release ZIParen eraikitzailea
└── docs/                     # README eta irakaskuntza-gida es/en/eu/ast hizkuntzetan, sektore-katalogoa eta GitHub↔GitLab ispiluza
```

## Probak eta ispilua

Bi bertsioek `--self-test` dute (datuen karga, `agr` bakarrik idazteak nekazaritza-sektorea iragazten duela, azentuekin/azenturik gabeko bilaketak, hainbat hitz, pertsonaren arabera, sektorea/mota/eremua iragazkiak, eta CSV/JSON esportazioa sektore-kodearekin eta hizkuntzak). Java bertsioak JUnit 5 probak ere baditu (`mvn test`). GitHub Actionsen eta GitLab CIan bi bertsioak berreraikitzen dira push bakoitzean.

Biltegia GitHuben bizi da eta **GitLaben automatikoki ispilatzen da bi noranzkoetan** (GitHubera bultzatzeak berehala ispilatzen du GitLabera; GitLab→GitHub GitHub Actionseko 10 minutuko ispilu programatuarekin egiten da, 2026-12-13an bi noranzkoetan egiaztatuta, gehi CIko babes-joboa). Xehetasunak eta tokenen txandakatzea [`MIRROR.md`](MIRROR.md) dokumentuan.

## Lizentzia eta datuak

Kodea **MIT** lizentziapean (ikus [`../LICENSE`](../LICENSE)). Datuak atari ofizialetatik datoz (SEPI, ministerioak, Madrilgo Erkidegoko Gardentasun Ataria eta entitateen webgune publikoak); erabili karta bakoitzean estekatutako iturria egiaztatuta. Lege-oharra [`../README.md`](../README.md#aviso-legal) gaztelaniazko READMEan.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
