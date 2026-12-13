# Catálogo de sectores — teclea las 3 iniciales

Cada sector tiene un **código de 3 letras** (las primeras tres letras de su concepto clave, sin acentos) y su **propia carpeta** en `data/<codigo>/` con su `<codigo>.csv` y `<codigo>.json`.

Para abrir un sector, teclea solo su código en el buscador — p. ej. para el sector **agr**ario teclea **`agr`**, igual que habrás adivinado 😉 — o usa `--sector agr` en consola, `sector agr` / `agr` en la consola interactiva, o el desplegable «Sector» de la ventana.

Catálogo de datos: [`data/sectores.csv`](../data/sectores.csv) · Consolidado generado: [`data/empresas_publicas_espana.csv`](../data/empresas_publicas_espana.csv) (regenerado con `python3 tools/clasificar_por_sector.py`).

---

## `adm` — Administración general y servicios públicos transversales

**4 entidades** · Carpeta: [`data/adm/`](../data/adm) · Ficheros: [`adm.csv`](../data/adm/adm.csv) · [`adm.json`](../data/adm/adm.json)

```bash
java -jar paginas.jar --sector adm --detalle
java -jar paginas.jar --buscar adm        # «adm» a secas = este sector
```

- **Agencia de Seguridad y Emergencias Madrid 112** (Comunidad de Madrid) — Ente público / Agencia · Tel.: —
- **Fábrica Nacional de Moneda y Timbre – Real Casa de la Moneda (FNMT-RCM)** (Estatal) — Entidad pública empresarial · Tel.: —
- **SEPI (Sociedad Estatal de Participaciones Industriales, S.M.E.)** (Estatal) — Sociedad mercantil estatal (holding público) · Tel.: —
- **Sociedad Estatal Loterías y Apuestas del Estado, S.A. S.M.E. (SELAE)** (Estatal) — Sociedad mercantil estatal · Tel.: —

## `agr` — Agrario, agroalimentario y desarrollo rural

**6 entidades** · Carpeta: [`data/agr/`](../data/agr) · Ficheros: [`agr.csv`](../data/agr/agr.csv) · [`agr.json`](../data/agr/agr.json)

```bash
java -jar paginas.jar --sector agr --detalle
java -jar paginas.jar --buscar agr        # «agr» a secas = este sector
```

- **CETARSA (Compañía Española de Tabaco en Rama, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 927 53 31 61
- **Fundación IMDEA ALIMENTACIÓN** (Comunidad de Madrid) — Fundación · Tel.: —
- **Grupo MERCASA (Red de Mercas)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 350 06 09
- **Grupo TRAGSA (Empresa de Transformación Agraria, S.A. S.M.E. y Tragsatec)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 396 34 00
- **Mercamadrid, S.A.** (Ayuntamiento de Madrid) — Sociedad mercantil pública municipal · Tel.: +34 917 850 000
- **SAECA (Sociedad Anónima Estatal de Caución Agraria)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 209 37 00

## `agu` — Agua, medio ambiente y residuos

**7 entidades** · Carpeta: [`data/agu/`](../data/agu) · Ficheros: [`agu.csv`](../data/agu/agu.csv) · [`agu.json`](../data/agu/agu.json)

```bash
java -jar paginas.jar --sector agu --detalle
java -jar paginas.jar --buscar agu        # «agu» a secas = este sector
```

- **Canal Extensia, S.A.U.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 545 10 00
- **Canal Gestión Lanzarote, S.A.U.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 928 595 900
- **Canal de Isabel II, Ente Público** (Comunidad de Madrid) — Ente público / Agencia · Tel.: 91 545 12 34
- **Canal de Isabel II, S.A.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 545 12 34
- **Fundación Canal De Isabel II** (Comunidad de Madrid) — Fundación · Tel.: 915 451 501
- **Fundación IMDEA AGUA** (Comunidad de Madrid) — Fundación · Tel.: —
- **Sociedad Estatal Aguas de las Cuencas de España, S.A. S.M.E. (ACUAES)** (Estatal) — Sociedad mercantil estatal · Tel.: —

## `com` — Comunicación y medios públicos

**6 entidades** · Carpeta: [`data/com/`](../data/com) · Ficheros: [`com.csv`](../data/com/com.csv) · [`com.json`](../data/com/com.json)

```bash
java -jar paginas.jar --sector com --detalle
java -jar paginas.jar --buscar com        # «com» a secas = este sector
```

- **Agencia EFE, S.A. S.M.E.** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 346 72 45
- **Corporación RTVE, S.A. S.M.E.** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 581 70 00
- **Ente Público RTVE, en liquidación** (Estatal) — Ente público estatal en liquidación · Tel.: 91 581 74 53
- **Grupo Correos (Sociedad Estatal Correos y Telégrafos, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 519 71 97
- **Hispasat, S.A.** (Estatal) — Participación pública minoritaria significativa (SEPI) · Tel.: —
- **Radio Televisión Madrid, S.A.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 512 82 00

## `cul` — Cultura, turismo y deporte

**14 entidades** · Carpeta: [`data/cul/`](../data/cul) · Ficheros: [`cul.csv`](../data/cul/cul.csv) · [`cul.json`](../data/cul/cul.json)

```bash
java -jar paginas.jar --sector cul --detalle
java -jar paginas.jar --buscar cul        # «cul» a secas = este sector
```

- **Consorcio Alcalá de Henares Patrimonio de la Humanidad** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Fundación Arco** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Ballet Español de la Comunidad de Madrid** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Centro de Poesía José Hierro** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Felipe II** (Comunidad de Madrid) — Fundación · Tel.: 91 488 44 59
- **Fundación Madrid Film Commission** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Madrid por el Deporte** (Comunidad de Madrid) — Fundación · Tel.: 91 276 72 59
- **Fundación Orquesta y Coro de la Comunidad de Madrid (ORCAM)** (Comunidad de Madrid) — Fundación · Tel.: 91 181 12 73
- **Hipódromo de la Zarzuela, S.A. S.M.E.** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 740 05 40
- **IFEMA Madrid (Consorcio)** (Comunidad y Ayuntamiento de Madrid) — Consorcio / organismo · Tel.: 91 722 50 00
- **Madrid Cultura y Turismo, S.A.U.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: —
- **Madrid Destino, Cultura, Turismo y Negocio, S.A.U.** (Ayuntamiento de Madrid) — Sociedad mercantil pública municipal · Tel.: —
- **Madrid Espacios y Congresos, S.A.U.** (Ayuntamiento de Madrid) — Sociedad mercantil pública municipal · Tel.: —
- **Paradores de Turismo de España, S.A. S.M.E.** (Estatal) — Sociedad mercantil estatal · Tel.: —

## `def` — Defensa e industria de defensa

**2 entidades** · Carpeta: [`data/def/`](../data/def) · Ficheros: [`def.csv`](../data/def/def.csv) · [`def.json`](../data/def/def.json)

```bash
java -jar paginas.jar --sector def --detalle
java -jar paginas.jar --buscar def        # «def» a secas = este sector
```

- **Grupo Navantia (Navantia, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 335 84 00
- **Indra Sistemas, S.A.** (Estatal) — Participación pública minoritaria significativa (SEPI: 27,99 %) · Tel.: —

## `dig` — Digitalización, telecomunicaciones y ciberseguridad

**8 entidades** · Carpeta: [`data/dig/`](../data/dig) · Ficheros: [`dig.csv`](../data/dig/dig.csv) · [`dig.json`](../data/dig/dig.json)

```bash
java -jar paginas.jar --sector dig --detalle
java -jar paginas.jar --buscar dig        # «dig» a secas = este sector
```

- **Agencia de Ciberseguridad de la Comunidad de Madrid** (Comunidad de Madrid) — Ente público / Agencia · Tel.: —
- **Agencia para la Administración Digital de la Comunidad de Madrid** (Comunidad de Madrid) — Ente público / Agencia · Tel.: —
- **EPICOM** (Estatal) — Participación pública minoritaria significativa (SEPI: 40 %) · Tel.: —
- **Fundación IMDEA NETWORKS** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación IMDEA SOFTWARE** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Rogelio Segovia para el Desarrollo de las Telecomunicaciones (Fundetel)** (Comunidad de Madrid) — Fundación · Tel.: 91 067 26 24
- **Red.es (Entidad Pública Empresarial)** (Estatal) — Entidad pública empresarial · Tel.: —
- **Universitas XXI, Soluciones y Tecnología para la Universidad, S.A.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 382 21 40

## `edu` — Educación, ciencia e investigación

**23 entidades** · Carpeta: [`data/edu/`](../data/edu) · Ficheros: [`edu.csv`](../data/edu/edu.csv) · [`edu.json`](../data/edu/edu.json)

```bash
java -jar paginas.jar --sector edu --detalle
java -jar paginas.jar --buscar edu        # «edu» a secas = este sector
```

- **A.I.E. Centro Superior de Investigación del Automóvil y de la Seguridad Vial** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 910 678 866
- **Alcalingua, Universidad de Alcalá, S.R.L.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 881 23 78
- **Ciudad Residencial Universitaria, S.A. (CRUSA)** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 918801487
- **Consorcio para la Cooperación Bibliotecaria (Madroño)** (Comunidad de Madrid) — Consorcio · Tel.: 91 398 61 61
- **Fundación General de la Universidad Complutense de Madrid** (Comunidad de Madrid) — Fundación · Tel.: 91 394 84 06
- **Fundación General de la Universidad Politécnica de Madrid** (Comunidad de Madrid) — Fundación · Tel.: 915 33 99 78
- **Fundación General de la Universidad de Alcalá** (Comunidad de Madrid) — Fundación · Tel.: 918 79 74 10
- **Fundación IMDEA MATERIALES** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación IMDEA NANOCIENCIA** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación José Entrecanales Ibarra** (Comunidad de Madrid) — Fundación · Tel.: 686 820 074
- **Fundación Marqués de Suanzes** (Comunidad de Madrid) — Fundación · Tel.: 910 67 61 58
- **Fundación Parque Científico de Madrid** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Premio Arce** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación Universitaria Fray Francisco Jiménez de Cisneros** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación de la Universidad Autónoma de Madrid (FUAM)** (Comunidad de Madrid) — Fundación · Tel.: 91 497 87 28
- **Fundación interuniversitaria Fernando González Bernáldez para los Espacios Naturales** (Comunidad de Madrid) — Fundación · Tel.: 91 497 7676
- **Fundación para el conocimiento Madri+d** (Comunidad de Madrid) — Fundación · Tel.: —
- **Universidad Autónoma de Madrid** (Comunidad de Madrid) — Universidad pública · Tel.: —
- **Universidad Carlos III** (Comunidad de Madrid) — Universidad pública · Tel.: 91 624 95 00
- **Universidad Complutense de Madrid** (Comunidad de Madrid) — Universidad pública · Tel.: 91 452 0400
- **Universidad Politécnica de Madrid** (Comunidad de Madrid) — Universidad pública · Tel.: —
- **Universidad Rey Juan Carlos** (Comunidad de Madrid) — Universidad pública · Tel.: —
- **Universidad de Alcalá** (Comunidad de Madrid) — Universidad pública · Tel.: 91 885 50 00

## `ene` — Energía, nuclear y minería

**8 entidades** · Carpeta: [`data/ene/`](../data/ene) · Ficheros: [`ene.csv`](../data/ene/ene.csv) · [`ene.json`](../data/ene/ene.json)

```bash
java -jar paginas.jar --sector ene --detalle
java -jar paginas.jar --buscar ene        # «ene» a secas = este sector
```

- **ENRESA (Empresa Nacional de Residuos Radiactivos, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal · Tel.: —
- **Fundación IMDEA ENERGIA** (Comunidad de Madrid) — Fundación · Tel.: —
- **Fundación de la Energía de la Comunidad de Madrid** (Comunidad de Madrid) — Fundación · Tel.: 913 53 21 97
- **Grupo ENSA (Equipos Nucleares, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 94 220 01 01
- **Grupo ENUSA (ENUSA Industrias Avanzadas, S.A. S.M.E. y ENSA/ENWESA)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 347 42 00
- **Grupo HUNOSA (HUNOSA, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 985 10 73 00
- **MAYASA (Minas de Almadén y Arrayanes, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 396 16 66
- **Redeia, S.A. (Red Eléctrica)** (Estatal) — Participación pública minoritaria significativa (SEPI: 20 %) · Tel.: —

## `fin` — Finanzas públicas, seguros y banca pública

**6 entidades** · Carpeta: [`data/fin/`](../data/fin) · Ficheros: [`fin.csv`](../data/fin/fin.csv) · [`fin.json`](../data/fin/fin.json)

```bash
java -jar paginas.jar --sector fin --detalle
java -jar paginas.jar --buscar fin        # «fin» a secas = este sector
```

- **CESCE (Compañía Española de Seguros de Crédito a la Exportación, S.A.)** (Estatal) — Sociedad mercantil estatal · Tel.: 900 115 000
- **COFIDES (Compañía Española de Financiación del Desarrollo, S.A. S.M.E.)** (Estatal) — Sociedad mercantil estatal · Tel.: 91 562 60 08
- **COFIVACASA, S.A. S.M.E.** (Estatal) — Sociedad mercantil estatal (Grupo SEPI) · Tel.: 91 394 04 79
- **Consorcio de Compensación de Seguros** (Estatal) — Entidad pública empresarial · Tel.: 900 222 665
- **Instituto de Crédito Oficial (ICO)** (Estatal) — Entidad pública empresarial (entidad de crédito oficial) · Tel.: —
- **SAREB (Sociedad de Gestión de Activos Procedentes de la Reestructuración Bancaria, S.A.)** (Estatal) — Sociedad con participación pública significativa (FROB) · Tel.: —

## `ind` — Industria, comercio y promoción empresarial

**4 entidades** · Carpeta: [`data/ind/`](../data/ind) · Ficheros: [`ind.csv`](../data/ind/ind.csv) · [`ind.json`](../data/ind/ind.json)

```bash
java -jar paginas.jar --sector ind --detalle
java -jar paginas.jar --buscar ind        # «ind» a secas = este sector
```

- **Fundación Instituto Regional de Mediación y Arbitraje – IRMA - FSP** (Comunidad de Madrid) — Fundación · Tel.: 915 061 586
- **Fundación Madrid por la Competitividad** (Comunidad de Madrid) — Fundación · Tel.: —
- **Madrid Activa, S.A.U.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: —
- **SEPIDES (Sociedad Estatal de Promoción Industrial y Desarrollo Empresarial, E.P.E.)** (Estatal) — Entidad pública empresarial (Grupo SEPI) · Tel.: 91 396 14 61

## `san` — Sanidad y servicios sociales

**18 entidades** · Carpeta: [`data/san/`](../data/san) · Ficheros: [`san.csv`](../data/san/san.csv) · [`san.json`](../data/san/san.json)

```bash
java -jar paginas.jar --sector san --detalle
java -jar paginas.jar --buscar san        # «san» a secas = este sector
```

- **Agencia Madrileña para el Apoyo a las Personas Adultas con Discapacidad** (Comunidad de Madrid) — Ente público / Agencia · Tel.: 91 580 94 64
- **Agencia de Contratación Sanitaria de la Comunidad de Madrid** (Comunidad de Madrid) — Ente público / Agencia · Tel.: —
- **Fundación Clínica Universitaria de la Universidad Rey Juan Carlos** (Comunidad de Madrid) — Fundación · Tel.: 914 88 83 33
- **Fundación de Investigación Biomédica del Hospital Universitario de Getafe** (Comunidad de Madrid) — Fundación · Tel.: 91 683 93 60
- **Fundación para la Investigación Biomédica del Hospital Clínico San Carlos** (Comunidad de Madrid) — Fundación · Tel.: 91 330 37 93
- **Fundación para la Investigación Biomédica del Hospital Gregorio Marañón** (Comunidad de Madrid) — Fundación · Tel.: 91 426 51 15
- **Fundación para la Investigación Biomédica del Hospital Infantil Universitario Niño Jesús** (Comunidad de Madrid) — Fundación · Tel.: 608 718 339
- **Fundación para la Investigación Biomédica del Hospital Universitario 12 de Octubre** (Comunidad de Madrid) — Fundación · Tel.: 91 779 28 39
- **Fundación para la Investigación Biomédica del Hospital Universitario La Paz** (Comunidad de Madrid) — Fundación · Tel.: 91 727 75 76
- **Fundación para la Investigación Biomédica del Hospital Universitario Príncipe de Asturias** (Comunidad de Madrid) — Fundación · Tel.: 918878100
- **Fundación para la Investigación Biomédica del Hospital Universitario Puerta de Hierro Majadahonda** (Comunidad de Madrid) — Fundación · Tel.: 91 191 76 45
- **Fundación para la Investigación Biomédica del Hospital Universitario Ramón y Cajal** (Comunidad de Madrid) — Fundación · Tel.: 91 336 89 52
- **Fundación para la Investigación Biomédica del Hospital de La Princesa** (Comunidad de Madrid) — Fundación · Tel.: 91 520 24 76
- **Fundación para la Investigación e Innovación Biomédica de los H. U. Infanta Leonor y del Sureste** (Comunidad de Madrid) — Fundación · Tel.: 91 191 98 55
- **Fundación para la Investigación e Innovación Biomédica de los H. U. Infanta Sofía y el H.U. del Henares** (Comunidad de Madrid) — Fundación · Tel.: 91 191 53 98
- **Fundación para la Investigación e Innovación Biosanitaria de Atención Primaria de la Comunidad de Madrid** (Comunidad de Madrid) — Fundación · Tel.: 91 370 01 35
- **Hospital Universitario Fundación Alcorcón** (Comunidad de Madrid) — Entidad pública · Tel.: 916 219 400
- **Servicio Madrileño de Salud** (Comunidad de Madrid) — Ente público / Agencia · Tel.: —

## `tra` — Transporte, logística e infraestructuras

**10 entidades** · Carpeta: [`data/tra/`](../data/tra) · Ficheros: [`tra.csv`](../data/tra/tra.csv) · [`tra.json`](../data/tra/tra.json)

```bash
java -jar paginas.jar --sector tra --detalle
java -jar paginas.jar --buscar tra        # «tra» a secas = este sector
```

- **Adif Alta Velocidad** (Estatal) — Entidad pública empresarial · Tel.: —
- **Administrador de Infraestructuras Ferroviarias (Adif)** (Estatal) — Entidad pública empresarial · Tel.: —
- **Aena S.M.E., S.A.** (Estatal) — Sociedad mercantil estatal (participación mayoritaria del Estado) · Tel.: —
- **Agencia Logística de la Comunidad de Madrid** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 670 90 04
- **Consorcio Regional de Transportes de Madrid** (Comunidad y Ayuntamiento de Madrid) — Consorcio / organismo · Tel.: —
- **Empresa Municipal de Transportes de Madrid** (Ayuntamiento de Madrid) — Sociedad mercantil pública municipal · Tel.: 915 068 960
- **Metro de Madrid, S.A.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 379 88 00
- **Planifica Madrid, Proyectos y Obras, S.A.** (Comunidad de Madrid) — Sociedad mercantil pública · Tel.: 91 436 15 90
- **Puertos del Estado (Ente Público Puertos del Estado)** (Estatal) — Ente público empresarial · Tel.: —
- **Renfe-Operadora (Red Nacional de los Ferrocarriles Españoles, E.P.E.)** (Estatal) — Entidad pública empresarial · Tel.: —

## `viv` — Vivienda, urbanismo y suelo

**14 entidades** · Carpeta: [`data/viv/`](../data/viv) · Ficheros: [`viv.csv`](../data/viv/viv.csv) · [`viv.json`](../data/viv/viv.json)

```bash
java -jar paginas.jar --sector viv --detalle
java -jar paginas.jar --buscar viv        # «viv» a secas = este sector
```

- **Consorcio Urbanístico Ciudad Universitaria de Madrid** (Comunidad de Madrid) — Consorcio · Tel.: 913 94 63 81
- **Consorcio Urbanístico El Bañuelo** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico La Fortuna** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Leganés Norte** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Leganés Tecnológico** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Los Molinos-Buenavista** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Móstoles Sur** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Parla Este** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Parque Empresarial de la Carpetania** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Rivas** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio Urbanístico Área Tecnológica del Sur (TECNOGETAFE)** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Consorcio para Urbanización Integral del PERI II y III de Montencinar** (Comunidad de Madrid) — Consorcio · Tel.: —
- **Empresa Municipal de la Vivienda y Suelo de Madrid (EMVS Madrid)** (Ayuntamiento de Madrid) — Sociedad mercantil pública municipal · Tel.: 915 167 500
- **SEGIPSA (Sociedad Estatal de Gestión Inmobiliaria de Patrimonio Estatal, S.A.)** (Estatal) — Sociedad mercantil estatal · Tel.: —
