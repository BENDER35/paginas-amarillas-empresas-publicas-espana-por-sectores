# Guía didáctica — Páginas Amarillas de las Empresas Públicas de España por Sectores

*Para aprender a usar el programa paso a paso, entender qué es una empresa pública, moverte por sectores tecleando sus 3 iniciales (`agr`, `ene`, `san`…) y practicar con ejemplos reales. Disponible también en [English](GUIA-DIDACTICA-en.md) · [Euskara](GUIA-DIDACTICA-eu.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md).*

---

## 1. ¿Qué es una empresa pública?

Una **empresa pública** es una entidad que presta un servicio de interés general (transporte, agua, vivienda, energía…) y cuyo capital o tutela depende de una administración pública. En esta versión hay **tres ámbitos**:

- el **Estatal** (SEPI y su grupo —Correos, Navantia, Tragsa, ENUSA, RTVE, Mercasa…—, entidades públicas empresariales como Adif, Renfe, Puertos del Estado o el ICO, y participaciones públicas significativas como Indra o Redeia),
- la **Comunidad de Madrid** (metro, Canal de Isabel II, hospitales, universidades públicas…) y
- el **Ayuntamiento de Madrid** (EMT de autobuses, EMVS de vivienda, Mercamadrid, IFEMA…).

No todas tienen la misma forma jurídica. En este programa distinguimos:

| Tipo | Ejemplo | Idea clave |
|---|---|---|
| Sociedad mercantil estatal / pública | Correos, Metro de Madrid, S.A.; Canal de Isabel II, S.A. | Empresa como cualquier otra, pero de titularidad pública |
| Entidad pública empresarial / Ente público | Adif, Renfe-Operadora, ICO, Red.es | Organismo con personalidad propia al servicio de una administración |
| Participación pública significativa | Indra (SEPI 27,99 %), Redeia (20 %) | El Estado no la controla al completo, pero participa de forma relevante |
| Fundación pública / Consorcio | Fundación IMDEA Energía; Fundación Canal | Patrimonio o colaboración de varias administraciones para un fin de interés general |
| Universidad pública | Universidad Complutense; Universidad Politécnica | Docencia e investigación con financiación pública |

## 2. Los sectores: teclea sus iniciales

Los datos están en **carpetas separadas por sector**, y cada sector se abre tecleando su **código de 3 letras**: para el sector **agr**ario tecleas **`agr`** (como habrás adivinado 😉), para energía `ene`, para sanidad `san`, para transporte `tra`…

| Código | Sector | Dónde están sus datos |
|---|---|---|
| `agr` | Agrario, agroalimentario y desarrollo rural | `data/agr/agr.csv` |
| `agu` | Agua, medio ambiente y residuos | `data/agu/agu.csv` |
| `ene` | Energía, nuclear y minería | `data/ene/ene.csv` |
| `tra` | Transporte, logística e infraestructuras | `data/tra/tra.csv` |
| `san` | Sanidad y servicios sociales | `data/san/san.csv` |
| `edu` | Educación, ciencia e investigación | `data/edu/edu.csv` |
| `cul` | Cultura, turismo y deporte | `data/cul/cul.csv` |
| `com` | Comunicación y medios públicos | `data/com/com.csv` |
| `def` | Defensa e industria de defensa | `data/def/def.csv` |
| `dig` | Digitalización, telecomunicaciones y ciberseguridad | `data/dig/dig.csv` |
| `fin` | Finanzas públicas, seguros y banca pública | `data/fin/fin.csv` |
| `ind` | Industria, comercio y promoción empresarial | `data/ind/ind.csv` |
| `viv` | Vivienda, urbanismo y suelo | `data/viv/viv.csv` |
| `adm` | Administración general y servicios públicos transversales | `data/adm/adm.csv` |

El catálogo completo está en `data/sectores.csv` y en [`SECTORES.md`](SECTORES.md). Hay tres formas equivalentes de abrir un sector:

1. **En la ventana**, escribe solo `agr` en «Texto a buscar» — o elige `agr — Agrario…` en el desplegable «Sector».
2. **En consola**, `--sector agr` (también vale el nombre completo).
3. **En la consola interactiva**, escribe `agr` a secas, `sector agr` o `sectores` para ver el catálogo.

> 💡 Truco: escribir **solo el código** (`agr`, `ene`, `san`) en cualquier buscador equivale a filtrar por ese sector. Escribir `agr agua` ya no es «solo un código»: busca palabras en todos los campos.

## 3. ¿Qué datos guarda el programa?

Por cada una de las **130 entidades** el programa guarda (ámbito estatal: fichas oficiales de SEPI y webs oficiales de cada entidad, verificadas el 2026-12-13; ámbito Madrid: Portal de Transparencia, verificadas el 2026-12-11):

- **Nombre** y **código de sector** de 3 letras (`agr`, `ene`…), más el **sector de actividad**.
- **Tipo**, **ámbito** (Estatal / Comunidad de Madrid / Ayuntamiento de Madrid) y **organismo de adscripción** (ministerio, consejería o ente del que depende).
- **Contacto**: dirección, teléfono, correo electrónico y web —cuando la fuente oficial lo publica—.
- **Persona de referencia**: el titular/responsable, presidente/a o consejero/a delegado/a que nombra la ficha oficial. Si no consta, verás «Consultar organigrama oficial» y el enlace a la fuente.
- **Estado** (activa o en liquidación), **fuente oficial** (URL) y **fecha de verificación**.

> 💡 Piensa en cada entidad como una **tarjeta de visita** guardada en un cajón rotulado por sector (`agr`, `ene`…). Buscar es encontrar la tarjeta correcta; teclear `agr` es abrir directamente el cajón agrario.

## 4. Primera puesta en marcha

### En Linux (Java)
Necesitas Java 17 o superior. Comprueba tu versión:
```bash
java -version
```
Ejecuta el programa (desde la carpeta donde descomprimiste el ZIP):
```bash
java -jar paginas-amarillas-empresas-publicas-espana-por-sectores-1.0.0-jar-with-dependencies.jar
```
Se abre una ventana. ¡Ya está! Sin argumentos, el programa abre la ventana gráfica siempre que haya pantalla.

### En Windows (.NET)
Necesitas Windows 10/11 de 64 bits. No hace falta instalar nada más: haz doble clic en
`PaginasAmarillas-EmpresasPublicasPorSectores.exe` (versión autónoma de la release «todo en uno»).

## 5. Buscar paso a paso (ventana gráfica)

1. **Escribe en «Texto a buscar»** una palabra: `metro`, `agua`, `vivien`, `IMDEA`… — o solo el código de un sector: `agr`, `ene`, `san`, `tra`…
   - Da igual que pongas acentos o mayúsculas: `television` encuentra «Radio Televisión Madrid».
   - Si escribes varias palabras (`canal agua`), deben aparecer **todas** (en cualquier campo).
2. **Filtra** con los desplegables «Sector», «Tipo» y «Ámbito» (p. ej. Sector = *agr — Agrario*, Tipo = *Fundación*).
3. **Pulsa una empresa** de la lista: abajo verás su ficha completa con código de sector, teléfono, correo, persona de referencia, fuente oficial y fecha de verificación.
4. **Exportar…** guarda la lista visible en un fichero CSV o JSON (con la columna `codigo_sector`) para usarla en una hoja de cálculo.

### Ejemplos guiados
- 🔎 Escribir `agr` → las 6 entidades agrarias: Grupo TRAGSA, Grupo MERCASA, SAECA, CETARSA y las madrileñas Fundación IMDEA Alimentación y AgroMadrid.
- 🔎 Escribir `ene` → ENUSA, ENSA, HUNOSA, ENRESA, Redeia, MAYASA y dos entidades madrileñas de energía.
- 🔎 Buscar `metro` → Metro de Madrid, S.A. — teléfono 91 379 88 00, persona de referencia según la ficha.
- 🔎 Buscar `canal agua` → Canal de Isabel II (ente público y sociedad), Canal Extensia, Canal Gestión Lanzarote y Fundación Canal.
- 🔎 Filtrar Tipo = *Universidad pública* → las seis universidades públicas madrileñas (sector `edu`).

## 6. Buscar desde la consola (también vale en Windows)

La consola es como la ventana pero escribiendo órdenes. Es muy útil para repetir búsquedas o guardar resultados.

```bash
# Java (Linux/macOS/Windows)
java -jar paginas.jar --sector agr --detalle      # el sector agrario, con ficha
java -jar paginas.jar --sector ene               # el sector de energía
java -jar paginas.jar --sectores                 # los 14 sectores y su nº de entidades
java -jar paginas.jar --buscar agr               # «agr» a secas = sector agrario
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --sector edu
java -jar paginas.jar --datos data/agr --listar   # cargar directamente una carpeta de sector
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                      # consola interactiva: agr | sector agr | sectores | …
java -jar paginas.jar --ayuda                    # ver todas las opciones
```

```powershell
# Windows (.NET consola, incluida en el código fuente)
.\PaginasAmarillas.Cli.exe --sector agr --detalle
```
Nota: en la ventana de Windows (.exe gráfico) no hace falta consola; la versión de consola .NET comparte la misma lógica y sirve para pruebas y automatización.

**Consola interactiva:** al ejecutarla sin búsqueda muestra el indicador `buscar>`. Escribe:
```
agr
sector ene
sectores
buscar metro
listar
ayuda
salir
```

## 7. Cambiar el idioma

La interfaz está en **cuatro idiomas**. En la ventana, usa el selector «Idioma». En la consola:
```bash
java -jar paginas.jar --buscar metro --idioma en     # English
java -jar paginas.jar --buscar metro --idioma eu     # Euskara
java -jar paginas.jar --buscar metro --idioma ast    # Asturianu (bable)
java -jar paginas.jar --buscar metro --idioma es     # Español (por defecto)
```

## 8. Entender la ficha de una empresa

Ejemplo (Grupo TRAGSA, sector `agr`):
- **Código de sector** `agr — Desarrollo rural, obras agrarias…` · **Tipo** Sociedad mercantil estatal (Grupo SEPI) · **Ámbito** Estatal
- **Organismo de adscripción** SEPI — el programa resume de qué ente depende.
- **Teléfono** 91 396 34 00 · **Correo** informacion@tragsa.es
- **Persona de referencia**: nombre y cargo tal como figuran en la ficha oficial.
- **Fuente oficial**: el enlace a la ficha (SEPI, ministerio o Portal de Transparencia). **Pulsa siempre esa fuente** para confirmar que el dato sigue vigente.

## 9. Privacidad y buen uso (importante)

- Las personas citadas son **responsables públicos** (altos cargos o titulares) según fichas oficiales públicas: no se incluyen teléfonos ni correos personales.
- Los datos son una **fotografía** (ámbito estatal: 2026-12-13; Madrid: 2026-12-11). Los cargos y teléfonos cambian: verifica en la fuente enlazada antes de usar un dato para gestiones oficiales, contratación o envíos.
- El programa funciona **sin conexión**: todo el trabajo (buscar, filtrar, exportar) ocurre en tu ordenador. Solo la actualización de datos consulta internet.

## 10. Para curiosos: compilar y comprobar que todo funciona

```bash
java -jar paginas.jar --self-test        # 15 comprobaciones automáticas (versión Java)
# En .NET:
PaginasAmarillas.Cli --self-test         # las mismas 15 comprobaciones
cd java && mvn test                      # tests JUnit 5 de la versión Java
python3 tools/clasificar_por_sector.py --check   # validar las 14 carpetas por sector
```

Si algo falla, el programa termina con un código distinto de cero y un mensaje que explica qué pasó (por ejemplo, si no encuentra el fichero de datos te sugiere `--datos <ruta>` o la variable `PAGINAS_AMARILLAS_DATOS`).

## 11. Actualizar los datos

Cada sector vive en su carpeta `data/<cod>/<cod>.csv`. Para **añadir o corregir** una entidad, edítala en el CSV de su sector (respetando el `codigo_sector` de la carpeta) y regenera el consolidado:

```bash
python3 tools/clasificar_por_sector.py           # valida todas las carpetas y regenera data/empresas_publicas_espana.csv/.json
python3 tools/clasificar_por_sector.py --check   # solo validar (también lo ejecuta la CI)
```

Las dos aplicaciones (Java y .NET) leen **ese mismo consolidado**, así que una sola actualización sirve para ambas. Y si borras el consolidado, ambos programas saben leer directamente las carpetas por sector (`data/agr/agr.csv`, …).

## 12. Ejercicios propuestos

1. Escribe solo `agr` en el buscador. ¿Cuántas entidades agrarias hay? ¿Cuáles son estatales y cuáles madrileñas?
2. Escribe `tra` y busca «Adif» y «Metro de Madrid» en la lista. ¿Qué ámbitos tienen?
3. Encuentra el teléfono de Metro de Madrid y el de la EMT. ¿En qué ámbito y sector están?
4. Busca «IMDEA» y ordena mentalmente qué institutos aparecen. ¿Qué tipo de entidades son y a qué sector pertenecen?
5. Busca por persona: ¿qué empresas tienen a Jorge Rodrigo Domínguez como titular/presidente según su ficha?
6. Exporta a CSV todas las fundaciones del sector `edu` (`--sector edu --tipo Fundación --exportar fundaciones_edu.csv`) y ábrelo en tu hoja de cálculo.
7. Cambia el idioma a euskera o asturiano y repite la búsqueda `agr`. ¿Encuentra lo mismo? (Sí: los datos no cambian, solo la interfaz; el código `agr` funciona en todos los idiomas.)
8. Compila la versión Java desde el código (`cd java && mvn package`) y ejecuta `--self-test` sobre tu propio JAR.

## 13. Dónde está cada cosa

| Carpeta | Contenido |
|---|---|
| `data/<cod>/` | Datos por sector (`agr`, `ene`, `san`…), una carpeta por sector con su CSV y JSON |
| `data/sectores.csv` | Catálogo código → sector → carpeta |
| `data/empresas_publicas_espana.csv` | Consolidado generado (no editar a mano) |
| `java/` | Programa para Linux (Java/Swing + consola) |
| `dotnet/PaginasAmarillas.Windows/` | Programa para Windows (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Lógica común (buscador por sector, idiomas, pruebas) |
| `dotnet/PaginasAmarillas.Cli/` | Consola .NET (útil para pruebas) |
| `tools/clasificar_por_sector.py` | Valida las carpetas por sector y regenera el consolidado |
| `docs/` | Esta guía, los README en los cuatro idiomas y el catálogo de sectores |

¡A buscar por sectores! 🟡 — teclea `agr` y empieza.
