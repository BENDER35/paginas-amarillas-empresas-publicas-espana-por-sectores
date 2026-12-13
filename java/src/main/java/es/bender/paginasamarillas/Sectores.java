package es.bender.paginasamarillas;

import java.util.*;

/**
 * Catálogo de sectores: cada sector tiene un código de 3 letras (las
 * primeras tres letras del concepto clave, sin acentos) y su propio
 * directorio de datos en {@code data/<codigo>/}.
 *
 * <p>Ejemplos: para el sector <b>agr</b>ario se teclea {@code agr};
 * para <b>ene</b>rgía, {@code ene}; para <b>san</b>idad, {@code san};
 * para <b>tra</b>nsporte, {@code tra}; para <b>viv</b>ienda, {@code viv}.</p>
 *
 * <p>Este catálogo debe coincidir con {@code data/sectores.csv}
 * (lo comprueba {@code tools/clasificar_por_sector.py}).</p>
 */
public final class Sectores {

    private Sectores() { }

    /** Entrada del catálogo: código de 3 letras + nombre del sector. */
    public record Entrada(String codigo, String nombre) { }

    public static final List<Entrada> CATALOGO = List.of(
            new Entrada("adm", "Administración general y servicios públicos transversales"),
            new Entrada("agr", "Agrario, agroalimentario y desarrollo rural"),
            new Entrada("agu", "Agua, medio ambiente y residuos"),
            new Entrada("com", "Comunicación y medios públicos"),
            new Entrada("cul", "Cultura, turismo y deporte"),
            new Entrada("def", "Defensa e industria de defensa"),
            new Entrada("dig", "Digitalización, telecomunicaciones y ciberseguridad"),
            new Entrada("edu", "Educación, ciencia e investigación"),
            new Entrada("ene", "Energía, nuclear y minería"),
            new Entrada("fin", "Finanzas públicas, seguros y banca pública"),
            new Entrada("ind", "Industria, comercio y promoción empresarial"),
            new Entrada("san", "Sanidad y servicios sociales"),
            new Entrada("tra", "Transporte, logística e infraestructuras"),
            new Entrada("viv", "Vivienda, urbanismo y suelo")
    );

    private static final Map<String, String> POR_CODIGO = new HashMap<>();
    static {
        for (Entrada e : CATALOGO) POR_CODIGO.put(e.codigo(), e.nombre());
    }

    /** Nombre del sector para un código («agr» → «Agrario, …»), o «» si no existe. */
    public static String nombreDe(String codigo) {
        if (codigo == null) return "";
        return POR_CODIGO.getOrDefault(codigo.trim().toLowerCase(Locale.ROOT), "");
    }

    /** ¿Es un código de sector conocido (3 letras, p. ej. «agr»)? */
    public static boolean esCodigo(String texto) {
        return texto != null && POR_CODIGO.containsKey(texto.trim().toLowerCase(Locale.ROOT));
    }

    /**
     * Interpreta un texto tecleado por la persona usuaria como sector:
     * <ul>
     *   <li>el código de 3 letras: {@code agr};</li>
     *   <li>la etiqueta de la GUI: {@code agr — Agrario, …};</li>
     *   <li>el nombre (o su comienzo, sin acentos): {@code agrario}.</li>
     * </ul>
     * Devuelve el código («agr») o {@code ""} si el texto no es un sector.
     * Esto es lo que permite «teclear las iniciales del sector»:
     * escribir solo {@code agr} en el buscador muestra el sector agrario.
     */
    public static String codigoDeConsulta(String texto) {
        if (texto == null || texto.isBlank()) return "";
        String t = texto.trim();
        String bajo = BuscadorEmpresas.normalizar(t);
        // «agr — Agrario…» (desplegable) o «agr: …»
        String primero = bajo.split("[\\s—:\\-]+")[0];
        if (esCodigo(primero)) return primero;
        if (esCodigo(bajo)) return bajo;
        for (Entrada e : CATALOGO) {
            String nombre = BuscadorEmpresas.normalizar(e.nombre());
            if (bajo.equals(nombre) || nombre.startsWith(bajo + " ") || nombre.startsWith(bajo + ",")
                    || bajo.equals(nombre.split("[, ]")[0])) {
                return e.codigo();
            }
        }
        return "";
    }
}
