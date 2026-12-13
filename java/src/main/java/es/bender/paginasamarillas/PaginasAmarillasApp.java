package es.bender.paginasamarillas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.List;

/**
 * Páginas Amarillas de las Empresas Públicas de España por Sectores — versión Java (Linux).
 *
 * Sin argumentos abre la ventana gráfica (Swing). Con opciones trabaja en
 * consola, p. ej.:
 *   java -jar paginas.jar --sector agr --detalle     (sector agrario: teclea «agr»)
 *   java -jar paginas.jar --buscar "metro transporte"
 *   java -jar paginas.jar --listar --tipo "Fundación"
 *   java -jar paginas.jar --persona "Jorge Rodrigo"
 *   java -jar paginas.jar --buscar canal --exportar resultados.csv
 *   java -jar paginas.jar --self-test
 */
public class PaginasAmarillasApp {

    public static void main(String[] args) {
        Opciones op = Opciones.parsear(args);
        if (op.ayuda) { System.out.println(AYUDA); return; }

        Idiomas t = new Idiomas(op.idioma);
        BuscadorEmpresas buscador;
        try {
            buscador = BuscadorEmpresas.cargar(op.datos);
        } catch (IOException ex) {
            System.err.println("ERROR: " + ex.getMessage());
            System.exit(2); return;
        }

        if (op.selfTest) { System.exit(pruebaAutomatica(buscador) ? 0 : 1); return; }

        boolean modoConsola = op.cli || op.buscar != null || op.listar || op.persona != null
                || op.sector != null || op.sectores || op.exportar != null || GraphicsEnvironment.isHeadless();

        if (op.sectores) {
            System.out.println(t.get("sectores") + ":");
            for (Sectores.Entrada e : Sectores.CATALOGO) {
                System.out.printf("  %s  %s (%d)%n", e.codigo(), e.nombre(), buscador.buscarPorSector(e.codigo()).size());
            }
            return;
        }

        if (!modoConsola) {
            SwingUtilities.invokeLater(() -> new VentanaPrincipal(buscador, t, op).setVisible(true));
            return;
        }

        if (op.buscar != null || op.listar || op.persona != null || op.sector != null) {
            List<Empresa> r = aplicarFiltros(buscador, op);
            imprimir(buscador, r, t, op.detalle);
            if (op.exportar != null) exportar(buscador, r, op.exportar);
            return;
        }
        if (op.exportar != null) { exportar(buscador, buscador.todas(), op.exportar); return; }

        // Consola interactiva
        System.out.println("== " + t.get("titulo") + " ==");
        System.out.println(buscador.total() + " " + t.get("cargadas"));
        System.out.println(t.get("comandos"));
        Scanner sc = new Scanner(System.in, "UTF-8");
        while (true) {
            System.out.print(t.get("prompt"));
            if (!sc.hasNextLine()) break;
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String bajo = BuscadorEmpresas.normalizar(linea);
            if (bajo.equals(t.get("salir")) || bajo.equals("salir") || bajo.equals("exit") || bajo.equals("quit")) break;
            if (bajo.equals(t.get("ayuda")) || bajo.equals("ayuda") || bajo.equals("help")) {
                System.out.println(AYUDA); continue;
            }
            if (bajo.equals("listar") || bajo.equals("listar todas") || bajo.equals("list")) {
                imprimir(buscador, buscador.todas(), t, false); continue;
            }
            if (bajo.equals("sectores") || bajo.equals("sectors") || bajo.equals("sektoreak")) {
                for (Sectores.Entrada e : Sectores.CATALOGO) {
                    System.out.printf("  %s  %s (%d)%n", e.codigo(), e.nombre(), buscador.buscarPorSector(e.codigo()).size());
                }
                continue;
            }
            if (bajo.startsWith("sector ") || bajo.startsWith("sector:")) {
                imprimir(buscador, buscador.buscarPorSector(linea.substring(7).trim()), t, false); continue;
            }
            String texto = linea;
            for (String prefijo : new String[]{"buscar ", "search ", "bilatu ", "buscar:"}) {
                if (bajo.startsWith(BuscadorEmpresas.normalizar(prefijo))) { texto = linea.substring(prefijo.length()).trim(); break; }
            }
            imprimir(buscador, buscador.buscar(texto), t, false); // «agr» a secas = sector agrario
        }
    }

    static List<Empresa> aplicarFiltros(BuscadorEmpresas b, Opciones op) {
        List<Empresa> r;
        if (op.persona != null) r = b.buscarPorPersona(op.persona);
        else if (op.sector != null) r = b.buscarPorSector(op.sector);
        else if (op.buscar != null) r = b.buscar(op.buscar); // incluye «agr» = sector
        else r = b.todas();
        return b.filtrar(r, op.tipo, op.ambito, op.sectorCodigo());
    }

    static void imprimir(BuscadorEmpresas b, List<Empresa> r, Idiomas t, boolean detalle) {
        if (r.isEmpty()) { System.out.println(t.get("sin_resultados")); return; }
        System.out.println(r.size() + " " + t.get("resultados") + ":");
        for (Empresa e : r) {
            String tel = e.getTelefono().isBlank() ? "-" : e.getTelefono();
            System.out.printf("  %3d. %-58s | %-3s | %-30s | %s%n", e.getId(), recortar(e.getNombre(), 58), e.getCodigoSector(), recortar(e.getTipo(), 30), tel);
            if (detalle) System.out.println(indentar(e.ficha(t)));
        }
    }

    private static String recortar(String s, int n) { return s.length() > n ? s.substring(0, n - 1) + "…" : s; }
    private static String indentar(String s) { return s.replace("\n", "\n      "); }

    static void exportar(BuscadorEmpresas b, List<Empresa> filas, String destino) {
        try {
            Path p = Path.of(destino);
            if (destino.toLowerCase(Locale.ROOT).endsWith(".json")) b.exportarJson(p, filas);
            else b.exportarCsv(p, filas);
            System.out.println("Exportado: " + p.toAbsolutePath() + " (" + filas.size() + " filas)");
        } catch (IOException ex) {
            System.err.println("ERROR al exportar: " + ex.getMessage()); System.exit(2);
        }
    }

    /** Pruebas automáticas: devuelven true si todo pasa. Se ejecutan con --self-test. */
    static boolean pruebaAutomatica(BuscadorEmpresas b) {
        boolean ok = true;
        ok &= comprobar("carga >= 120 entidades", b.total() >= 120, "total=" + b.total());
        ok &= comprobar("sector 'agr' (Agrario) contiene Grupo TRAGSA",
                b.buscarPorSector("agr").stream().anyMatch(e -> e.getNombre().contains("TRAGSA")), "agr=" + b.buscarPorSector("agr").size());
        ok &= comprobar("buscar 'agr' a secas = sector agrario", b.buscar("agr").equals(b.buscarPorSector("agr")), "");
        ok &= comprobar("sector 'tra' contiene Metro de Madrid y Adif",
                b.buscarPorSector("tra").stream().anyMatch(e -> e.getNombre().contains("Metro de Madrid"))
                && b.buscarPorSector("tra").stream().anyMatch(e -> e.getNombre().contains("Adif")), "");
        ok &= comprobar("sector 'ene' contiene ENUSA y sector 'com' contiene Correos",
                b.buscarPorSector("ene").stream().anyMatch(e -> e.getNombre().contains("ENUSA"))
                && b.buscarPorSector("com").stream().anyMatch(e -> e.getNombre().contains("Correos")), "");
        ok &= comprobar("sector 'fin' contiene el Instituto de Crédito Oficial",
                b.buscarPorSector("fin").stream().anyMatch(e -> e.getNombre().contains("Instituto de Crédito Oficial")), "");
        ok &= comprobar("los 14 sectores del catálogo tienen entidades",
                Sectores.CATALOGO.stream().allMatch(e -> !b.buscarPorSector(e.codigo()).isEmpty()), "sectores=" + b.sectores().size());
        ok &= comprobar("buscar 'metro' encuentra Metro de Madrid",
                b.buscar("metro").stream().anyMatch(e -> e.getNombre().contains("Metro de Madrid")), "");
        ok &= comprobar("buscar sin acentos 'television' encuentra Radio Televisión Madrid",
                b.buscar("television").stream().anyMatch(e -> e.getNombre().contains("Radio Televisión")), "");
        ok &= comprobar("buscar 'canal agua' (multi-palabra)",
                b.buscar("canal agua").stream().anyMatch(e -> e.getNombre().contains("Canal de Isabel")), "");
        ok &= comprobar("buscar por persona 'Jorge Rodrigo'",
                b.buscarPorPersona("Jorge Rodrigo").size() >= 1, "");
        ok &= comprobar("filtro tipo=Fundación > 10",
                b.filtrar(b.todas(), "Fundación", "").size() > 10, "");
        ok &= comprobar("al menos 40 con teléfono", b.todas().stream().filter(e -> !e.getTelefono().isBlank()).count() >= 40, "");
        try {
            Path tmpCsv = Files.createTempFile("paginas-prueba", ".csv");
            Path tmpJson = Files.createTempFile("paginas-prueba", ".json");
            b.exportarCsv(tmpCsv, b.buscar("metro"));
            b.exportarJson(tmpJson, b.buscarPorSector("agr"));
            boolean csvSector = Files.readString(tmpCsv).contains("codigo_sector");
            boolean jsonSector = Files.readString(tmpJson).contains("\"codigo_sector\":\"agr\"");
            ok &= comprobar("exportar CSV/JSON con código de sector", csvSector && jsonSector, "");
            Files.deleteIfExists(tmpCsv); Files.deleteIfExists(tmpJson);
            ok &= comprobar("idiomas es/en/eu/ast cargan",
                    new Idiomas("eu").get("buscar").contains("Bilatu") && new Idiomas("ast").get("titulo").contains("Páxines"), "");
        } catch (IOException ex) {
            ok &= comprobar("exportar sin excepción", false, ex.getMessage());
        }
        System.out.println(ok ? "SELF-TEST: OK ✅" : "SELF-TEST: FALLO ❌");
        return ok;
    }


    private static boolean comprobar(String nombre, boolean condicion, String detalle) {
        System.out.println((condicion ? "  ✓ " : "  ✗ FALLO ") + nombre + (detalle.isBlank() ? "" : "  [" + detalle + "]"));
        return condicion;
    }

    static final String AYUDA = """
            Páginas Amarillas de las Empresas Públicas de España por Sectores (Java)

            Uso sin opciones: abre la ventana gráfica (si hay pantalla).
            En el buscador puedes teclear el código de 3 letras de un sector
            (p. ej. agr = Agrario, ene = Energía, san = Sanidad, tra = Transporte).

              --cli                 consola interactiva (vale teclear: agr, sector agr, sectores)
              --sector <cod|nombre> filtra por sector: agr, agu, com, cul, def, dig, edu,
                                    ene, fin, ind, san, tra, viv, adm (o el nombre completo)
              --sectores            lista los sectores y cuántas entidades tiene cada uno
              --buscar <texto>      busca en todos los campos (admite varias palabras;
                                    si es un código de sector, p. ej. agr, filtra por ese sector)
              --listar              lista todas las entidades
              --persona <texto>     busca en «persona de referencia»
              --buscar <texto> --detalle   muestra la ficha completa de cada resultado
              --tipo <tipo>         filtra por tipo (ver --listar y gira en la GUI)
              --ambito <ámbito>     filtra por ámbito (Estatal, Comunidad de Madrid…)
              --idioma es|en|eu|ast idioma de la interfaz (español, inglés, euskera, asturiano/bable)
              --datos <ruta.csv>    usa otro fichero de datos (o una carpeta de sector, p. ej. data/agr)
              --exportar <fichero>  exporta los resultados (.csv o .json) con su código de sector
              --self-test           ejecuta las pruebas automáticas
              --ayuda               esta ayuda

            Ejemplos:
              java -jar paginas.jar --sector agr --detalle
              java -jar paginas.jar --buscar agr
              java -jar paginas.jar --buscar "canal agua"
              java -jar paginas.jar --listar --tipo "Fundación" --idioma eu
              java -jar paginas.jar --persona "Jorge Rodrigo" --exportar altas.csv
            """;

    // ---------- Opciones ----------
    static class Opciones {
        String buscar, persona, tipo, ambito, idioma = "es", exportar, sector;
        Path datos;
        boolean ayuda, listar, detalle, cli, selfTest, gui, sectores;

        /** Código de sector normalizado para filtrar ("" = sin filtro de sector). */
        String sectorCodigo() {
            if (sector != null && !sector.isBlank()) return Sectores.codigoDeConsulta(sector);
            if (buscar != null && Sectores.esCodigo(BuscadorEmpresas.normalizar(buscar))) return Sectores.codigoDeConsulta(buscar);
            return "";
        }

        static Opciones parsear(String[] args) {
            Opciones o = new Opciones();
            int[] pos = {0};
            java.util.function.Supplier<String> valor = () -> pos[0] + 1 < args.length ? args[++pos[0]] : "";
            for (; pos[0] < args.length; pos[0]++) {
                String a = args[pos[0]];
                switch (a) {
                    case "--ayuda", "--help", "-h" -> o.ayuda = true;
                    case "--buscar", "-b" -> o.buscar = valor.get();
                    case "--persona" -> o.persona = valor.get();
                    case "--sector" -> o.sector = valor.get();
                    case "--sectores" -> o.sectores = true;
                    case "--tipo" -> o.tipo = valor.get();
                    case "--ambito" -> o.ambito = valor.get();
                    case "--idioma", "--lang" -> o.idioma = valor.get();
                    case "--datos" -> o.datos = Path.of(valor.get());
                    case "--exportar" -> o.exportar = valor.get();
                    case "--listar", "-l" -> o.listar = true;
                    case "--detalle", "-d" -> o.detalle = true;
                    case "--cli" -> o.cli = true;
                    case "--gui" -> o.gui = true;
                    case "--self-test" -> o.selfTest = true;
                    default -> {
                        if (a.startsWith("--buscar=")) o.buscar = a.substring(9);
                        else if (a.startsWith("--persona=")) o.persona = a.substring(10);
                        else if (a.startsWith("--sector=")) o.sector = a.substring(9);
                        else if (a.startsWith("--tipo=")) o.tipo = a.substring(7);
                        else if (a.startsWith("--ambito=")) o.ambito = a.substring(9);
                        else if (a.startsWith("--idioma=")) o.idioma = a.substring(9);
                        else if (a.startsWith("--lang=")) o.idioma = a.substring(7);
                        else if (a.startsWith("--datos=")) o.datos = Path.of(a.substring(8));
                        else if (a.startsWith("--exportar=")) o.exportar = a.substring(11);
                        else if (!a.startsWith("-")) o.buscar = a; // término suelto = búsqueda
                        else { System.err.println("Opción desconocida: " + a + " (usa --ayuda)"); }
                    }
                }
            }
            return o;
        }
    }

    // ---------- GUI Swing (Linux) ----------
    static class VentanaPrincipal extends JFrame {
        private final BuscadorEmpresas buscador;
        private Idiomas t;
        private final JTextField campoBuscar = new JTextField(28);
        private final JComboBox<String> comboSector = new JComboBox<>();
        private final JComboBox<String> comboTipo = new JComboBox<>();
        private final JComboBox<String> comboAmbito = new JComboBox<>();
        private final JComboBox<String> comboIdioma = new JComboBox<>();
        private final DefaultListModel<Empresa> modelo = new DefaultListModel<>();
        private final JList<Empresa> lista = new JList<>(modelo);
        private final JTextArea detalle = new JTextArea(18, 52);
        private final JLabel estado = new JLabel();

        VentanaPrincipal(BuscadorEmpresas buscador, Idiomas t, Opciones op) {
            super(t.get("titulo"));
            this.buscador = buscador; this.t = t;
            comboIdioma.setSelectedItem(Idiomas.nombreVisible(t.codigo()));

            JPanel sup = new JPanel(new FlowLayout(FlowLayout.LEFT));
            campoBuscar.setToolTipText(t.get("buscar"));
            JButton btnBuscar = new JButton("🔎");
            JButton btnListar = new JButton(t.get("listar"));
            JButton btnExportar = new JButton(t.get("exportar"));
            JLabel sectorLbl = new JLabel(t.get("sectores") + ":");
            sup.add(new JLabel(t.get("buscar") + ":")); sup.add(campoBuscar); sup.add(btnBuscar);
            sup.add(sectorLbl); sup.add(comboSector);
            sup.add(new JLabel(t.get("tipo") + ":")); sup.add(comboTipo);
            sup.add(new JLabel(t.get("ambito") + ":")); sup.add(comboAmbito);
            sup.add(new JLabel(t.get("idioma") + ":")); sup.add(comboIdioma);
            sup.add(btnListar); sup.add(btnExportar);

            detalle.setEditable(false); detalle.setLineWrap(true);
            detalle.setText(t.get("escribe_busqueda") + "\n\n" + t.get("titulo") + "\n" + buscador.total() + " " + t.get("cargadas"));

            JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(lista), new JScrollPane(detalle));
            split.setDividerLocation(260);
            add(sup, BorderLayout.NORTH); add(split, BorderLayout.CENTER); add(estado, BorderLayout.SOUTH);

            rellenarCombos();
            ActionListener refrescar = ev -> refrescar();
            btnBuscar.addActionListener(refrescar);
            btnListar.addActionListener(ev -> { campoBuscar.setText(""); comboSector.setSelectedIndex(0); refrescar(); });
            campoBuscar.addActionListener(refrescar);
            comboSector.addActionListener(refrescar);
            comboTipo.addActionListener(refrescar); comboAmbito.addActionListener(refrescar);
            comboIdioma.addActionListener(ev -> {
                String cod = switch (String.valueOf(comboIdioma.getSelectedItem())) {
                    case "English" -> "en"; case "Euskara" -> "eu"; case "Asturianu (bable)" -> "ast"; default -> "es";
                };
                VentanaPrincipal.this.t = new Idiomas(cod); setTitle(VentanaPrincipal.this.t.get("titulo")); sectorLbl.setText(VentanaPrincipal.this.t.get("sectores") + ":"); rellenarCombos(); refrescar();
                detalle.setText(VentanaPrincipal.this.t.get("escribe_busqueda"));
            });
            btnExportar.addActionListener(ev -> {
                JFileChooser fc = new JFileChooser();
                if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                    List<Empresa> actuales = new java.util.ArrayList<>();
                    modelo.elements().asIterator().forEachRemaining(actuales::add);
                    exportar(buscador, actuales, fc.getSelectedFile().getAbsolutePath());
                }
            });
            lista.addListSelectionListener(ev -> {
                Empresa sel = lista.getSelectedValue();
                if (sel != null) detalle.setText(sel.ficha(t));
            });

            setSize(980, 680); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            refrescar();
        }

        private void rellenarCombos() {
            comboSector.removeAllItems(); comboTipo.removeAllItems(); comboAmbito.removeAllItems(); comboIdioma.removeAllItems();
            comboSector.addItem(t.get("todos_sectores"));
            buscador.sectores().forEach(c -> comboSector.addItem(c + " — " + Sectores.nombreDe(c)));
            comboTipo.addItem(t.get("todos_tipos")); buscador.tipos().forEach(comboTipo::addItem);
            comboAmbito.addItem(t.get("todos_ambitos")); buscador.ambitos().forEach(comboAmbito::addItem);
            Idiomas.CODIGOS.forEach(c -> comboIdioma.addItem(Idiomas.nombreVisible(c)));
            comboIdioma.setSelectedItem(Idiomas.nombreVisible(t.codigo()));
        }

        private void refrescar() {
            // Teclear solo el código («agr») en el buscador también filtra por sector.
            List<Empresa> r = buscador.buscar(campoBuscar.getText());
            String tipo = String.valueOf(comboTipo.getSelectedItem());
            String ambito = String.valueOf(comboAmbito.getSelectedItem());
            String sector = String.valueOf(comboSector.getSelectedItem());
            if (tipo.equals(t.get("todos_tipos"))) tipo = "";
            if (ambito.equals(t.get("todos_ambitos"))) ambito = "";
            if (sector.equals(t.get("todos_sectores"))) sector = "";
            r = buscador.filtrar(r, tipo, ambito, sector);
            modelo.clear(); r.forEach(modelo::addElement);
            estado.setText(r.size() + " " + t.get("resultados"));
            if (r.isEmpty()) detalle.setText(t.get("sin_resultados"));
        }
    }
}
