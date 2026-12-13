# Páxines Amarilles de les Empreses Públiques d'España por Sectores

> Buscador de datos de contautu (teléfonu, corréu, direición, web) y persones de referencia (titular, presidente/a, conseyera/o delegáu/a) d'empreses públiques **de tolos sectores**, organizaes en **carpetes separaes por sector**.
>
> ✏️ **Teclea les iniciales del sector:** pal sector **agr**ariu teclea **`agr`** (como habrás adivináu 😉), pa enerxía `ene`, pa sanidá `san`, pa tresporte `tra`… El códigu de 3 lletres abre direutamente la carpeta d'esi sector: `data/agr/`, `data/ene/`, …
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores) · 🦊 GitLab (espeyu): [BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-espana-por-sectores) · 📦 Release en ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-espana-por-sectores/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [English](README.en.md) · [Euskara](README.eu.md) — 🪜 Guía didáutica: [Asturianu](GUIA-DIDACTICA-ast.md)

## Qué ye

La mesma idea que les «Páxines Amarilles de les Empreses Públiques de Madrid», pero **esta vez con empreses públiques de tolos sectores** y **en carpetes separaes por sector**:

- **130 entidaes** en total: **38 empreses y entidaes públiques estatales** (Grupu SEPI —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa…—, entidaes públiques empresariales —Adif, Renfe, Puertos del Estado, ICO, Red.es…— y participaciones públiques significatives) más les **92 entidaes públiques de Madrid** heredaes de la versión anterior, reclasificaes por sector.
- Cada entidá tien el so `codigo_sector` de **3 lletres** y vive na so carpeta: p. ex.'l Grupu TRAGSA ta en [`data/agr/`](../data/agr) porque `agr` son les iniciales de **agr**ariu.
- Por entidá: nome, códigu y nome de sector, tipu jurídicu, ámbitu (Estatal / Comunidá de Madrid / Conceyu de Madrid), sector d'actividá, organismu d'adscripción, direición, teléfonu, corréu, web, **persona de referencia** cuando la ficha oficial la noma, estáu, URL de la fonte oficial y fecha de verificación. Cuando un datu nun consta na ficha, el programa indícalu y enlaza a la fonte.

### Los 14 sectores (teclea les sos 3 iniciales)

| Códigu | Sector | Nº | Carpeta |
|---|---|---:|---|
| `agr` | Agrariu, agroalimentariu y desendolcu rural | 6 | [`data/agr/`](../data/agr) |
| `agu` | Agua, mediu ambiente y residuos | 7 | [`data/agu/`](../data/agu) |
| `ene` | Enerxía, nuclear y minería | 8 | [`data/ene/`](../data/ene) |
| `tra` | Tresporte, loxística ya infraestructures | 10 | [`data/tra/`](../data/tra) |
| `san` | Sanidá y servicios sociales | 18 | [`data/san/`](../data/san) |
| `edu` | Educación, ciencia ya investigación | 23 | [`data/edu/`](../data/edu) |
| `cul` | Cultura, turismu y deporte | 14 | [`data/cul/`](../data/cul) |
| `com` | Comunicación y medios públicos | 6 | [`data/com/`](../data/com) |
| `def` | Defensa ya industria de defensa | 2 | [`data/def/`](../data/def) |
| `dig` | Dixitalización, telecomunicaciones y ciberseguridá | 8 | [`data/dig/`](../data/dig) |
| `fin` | Finances públiques, seguros y banca pública | 6 | [`data/fin/`](../data/fin) |
| `ind` | Industria, comerciu y promoción empresarial | 4 | [`data/ind/`](../data/ind) |
| `viv` | Vivienda, urbanismu y suelu | 14 | [`data/viv/`](../data/viv) |
| `adm` | Alministración xeneral y servicios públicos tresversales | 4 | [`data/adm/`](../data/adm) |

Catálogu completu en [`../data/sectores.csv`](../data/sectores.csv) y en [`SECTORES.md`](SECTORES.md).

## Versiones

| Plataforma | Teunoloxía | Cómo s'executa |
|---|---|---|
| 🐧 **Linux** (tamién macOS/Windows) | **Java 17+** (Swing + consola, sin dependencies esternes) | `java -jar paginas-amarillas-empresas-publicas-espana-por-sectores-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` únicu autónomu na release) | Doble clic en `PaginasAmarillas-EmpresasPublicasPorSectores.exe` |
| Consola .NET (pruebes y automatización) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --sector agr` |

Ambes interfaces son **idéntiques en funciones** y comparten la mesma base de datos: [`../data/empresas_publicas_espana.csv`](../data/empresas_publicas_espana.csv) (y la so versión JSON), xenerada dende les carpetes por sector.

## Usu rápidu

### Teclea'l sector: `agr`, `ene`, `san`…

Hai tres formes equivalentes d'abrir un sector tecleando les sos iniciales:

1. **Na ventana gráfica**, escribe solo `agr` en «Testu a buscar» —o escoyi `agr — Agrario…` nel desplegable «Sector»— y vas ver les 6 entidaes agraries cola so ficha.
2. **Na consola**, `--sector agr` (tamién val el nome completu o la etiqueta `agr — Agrario…`):
   ```bash
   java -jar paginas.jar --sector agr --detalle
   java -jar paginas.jar --sector ene
   java -jar paginas.jar --sectores          # llista los 14 sectores col so nº d'entidaes
   ```
3. **Na consola interactiva**, escribe `agr` a secas, `sector agr` o `sectores`.

Y, como siempre, puedes buscar por cualquier testu (ensin importar acentos nin mayúscules) y esportar a CSV/JSON —la esportación incluye la columna `codigo_sector`—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --sector edu --idioma ast
java -jar paginas.jar --datos data/agr --listar     # cargar direutamente una carpeta de sector
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test
java -jar paginas.jar --cli                          # consola interactiva: buscar <testu> | agr | sector agr | sectores | llistar | salir
```
Na consola .NET los comandos son los mesmos.

🌍 La interfaz ta en **español, inglés, euskera y asturianu (bable)** (`--idioma es|en|eu|ast` o'l selector de la ventana).

## Datos y cómo actualizalos

- **Ámbitu estatal:** fiches oficiales de [SEPI](https://www.sepi.es/es/sectores/empresas) (empreses del grupu y participaciones) y webs oficiales de cada entidá (Adif, Renfe, ICO, Aena…), verificaes el **2026-12-13**. Inclúyense sociedaes mercantiles estatales, entidaes públiques empresariales y participaciones públiques significatives (marcaes como tales nel campu «tipu», p. ex. Indra o Redeia); nun se llisten participaciones testimoniales nin alministraciones autonómiques/locales distintes de Madrid.
- **Ámbitu Madrid:** les 92 entidaes de la versión anterior, estrayíes del [Portal de Tresparencia de la Comunidá de Madrid](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) y verificaes el 2026-12-11, reclasificaes agora por sector.
- **Añadir o correxir una entidá:** edítala nel CSV del so sector (`data/<cod>/<cod>.csv`, respetando'l `codigo_sector` de la carpeta) y rexenera'l consolidáu:
  ```bash
  python3 tools/clasificar_por_sector.py           # valida toles carpetes y rexenera data/empresas_publicas_espana.csv/.json
  python3 tools/clasificar_por_sector.py --check   # solo validar (tamién en CI)
  ```
- ⚠️ Los cargos y teléfonos camuden: **verifica siempre'l datu na web/fonte oficial enlazada** enantes d'un usu profesional o xurídicu.

## Compilar dende'l códigu

```bash
cd java && mvn package                                   # Java 17+, executa los tests JUnit 5
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasPorSectores.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Estructura del proyeutu

```
├── data/                     # Base de datos POR SECTORES — única fonte, compartida
│   ├── sectores.csv          # Catálogu: códigu (3 lletres) -> sector -> carpeta
│   ├── agr/  agu/  …         # Una carpeta por sector, col so <cod>.csv y <cod>.json (+ README)
│   └── empresas_publicas_espana.csv/.json   # Consolidáu xeneráu (nun editar a mano)
├── java/                     # Versión Java/Linux (Swing + consola, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Lóxica común: modelu, buscador por sector, CSV, idiomes, pruebes
│   ├── PaginasAmarillas.Windows/ # Ventana pa Windows (WinForms)
│   └── PaginasAmarillas.Cli/     # Consola .NET (mesma lóxica; permite probar en cualquier SO)
├── tools/                    # clasificar_por_sector.py: valida carpetes y rexenera'l consolidáu
├── scripts/                  # Compilación de la release en ZIP
└── docs/                     # README y guía didáutica en es/en/eu/ast, catálogu de sectores y espeyu GitHub↔GitLab
```

## Pruebes y espeyu

Ambes versiones inclúin `--self-test` (carga de datos, que `agr` a secas filtra'l sector agrariu, busques con/sin acentos, multi-palabra, por persona, filtros por sector/tipu/ámbitu y esportación CSV/JSON con códigu de sector ya idiomes). La versión Java además tien tests JUnit 5 (`mvn test`). En GitHub Actions y GitLab CI recompílense dambes versiones en cada push.

El repositoriu vive en GitHub y **espeya automáticamente en GitLab en dambes direeciones** (un push a GitHub espeya al instante en GitLab; GitLab→GitHub faise con un espeyu programáu cada 10 minutos en GitHub Actions, verificáu en dambes direeciones el 2026-12-13, más el job de CI de respaldu). Detalles y rotación de tokens en [`MIRROR.md`](MIRROR.md).

## Llicencia y datos

Códigu sol llicencia **MIT** (ver [`../LICENSE`](../LICENSE)). Los datos proceden de portales oficiales (SEPI, ministerios, Portal de Tresparencia de la Comunidá de Madrid y webs públiques de les entidaes); úsalos verificando la fonte enlazada en cada ficha. Mira l'avisu llegal nel [README n'español](../README.md#aviso-legal).

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
