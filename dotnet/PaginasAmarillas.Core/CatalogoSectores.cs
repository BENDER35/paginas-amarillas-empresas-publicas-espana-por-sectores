namespace PaginasAmarillas.Core;

/// <summary>
/// Catálogo de sectores: cada sector tiene un código de 3 letras (las
/// primeras tres letras del concepto clave, sin acentos) y su propio
/// directorio de datos en <c>data/&lt;codigo&gt;/</c>.
/// Ejemplos: para el sector <b>agr</b>ario se teclea <c>agr</c>;
/// para <b>ene</b>rgía, <c>ene</c>; para <b>san</b>idad, <c>san</c>;
/// para <b>tra</b>nsporte, <c>tra</c>; para <b>viv</b>ienda, <c>viv</c>.
/// Debe coincidir con «data/sectores.csv» (lo comprueba
/// «tools/clasificar_por_sector.py»).
/// </summary>
public static class CatalogoSectores
{
    public sealed record Entrada(string Codigo, string Nombre);

    public static readonly Entrada[] Catalogo =
    [
        new("adm", "Administración general y servicios públicos transversales"),
        new("agr", "Agrario, agroalimentario y desarrollo rural"),
        new("agu", "Agua, medio ambiente y residuos"),
        new("com", "Comunicación y medios públicos"),
        new("cul", "Cultura, turismo y deporte"),
        new("def", "Defensa e industria de defensa"),
        new("dig", "Digitalización, telecomunicaciones y ciberseguridad"),
        new("edu", "Educación, ciencia e investigación"),
        new("ene", "Energía, nuclear y minería"),
        new("fin", "Finanzas públicas, seguros y banca pública"),
        new("ind", "Industria, comercio y promoción empresarial"),
        new("san", "Sanidad y servicios sociales"),
        new("tra", "Transporte, logística e infraestructuras"),
        new("viv", "Vivienda, urbanismo y suelo"),
    ];

    private static readonly Dictionary<string, string> PorCodigo =
        Catalogo.ToDictionary(e => e.Codigo, e => e.Nombre);

    /// <summary>Nombre del sector para un código («agr» → «Agrario, …»), o «» si no existe.</summary>
    public static string NombreDe(string? codigo) =>
        PorCodigo.TryGetValue((codigo ?? "").Trim().ToLowerInvariant(), out var n) ? n : "";

    /// <summary>¿Es un código de sector conocido (3 letras, p. ej. «agr»)?</summary>
    public static bool EsCodigo(string? texto) =>
        texto != null && PorCodigo.ContainsKey(texto.Trim().ToLowerInvariant());

    /// <summary>
    /// Interpreta un texto tecleado como sector: el código de 3 letras
    /// («agr»), la etiqueta «agr — Agrario…» del desplegable, o el nombre
    /// del sector (sin acentos). Devuelve el código o «» si no es un sector.
    /// Permite «teclear las iniciales del sector»: escribir solo «agr»
    /// en el buscador muestra el sector agrario.
    /// </summary>
    public static string CodigoDeConsulta(string? texto)
    {
        if (string.IsNullOrWhiteSpace(texto)) return "";
        var bajo = BuscadorEmpresas.Normalizar(texto.Trim());
        var primero = bajo.Split([' ', '—', ':', '-'], StringSplitOptions.RemoveEmptyEntries).FirstOrDefault() ?? "";
        if (EsCodigo(primero)) return primero;
        if (EsCodigo(bajo)) return bajo;
        foreach (var e in Catalogo)
        {
            var nombre = BuscadorEmpresas.Normalizar(e.Nombre);
            var primeraPalabra = nombre.Split([',', ' '], StringSplitOptions.RemoveEmptyEntries).FirstOrDefault();
            if (bajo == nombre || bajo == primeraPalabra ||
                nombre.StartsWith(bajo + " ") || nombre.StartsWith(bajo + ","))
                return e.Codigo;
        }
        return "";
    }
}
