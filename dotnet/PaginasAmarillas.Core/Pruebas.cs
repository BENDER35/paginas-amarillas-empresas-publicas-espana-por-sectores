namespace PaginasAmarillas.Core;

/// <summary>Pruebas automáticas compartidas (se ejecutan con --self-test).</summary>
public static class Pruebas
{
    public static bool Ejecutar(BuscadorEmpresas b)
    {
        bool ok = true;
        bool Comprobar(string nombre, bool condicion, string detalle = "")
        {
            Console.WriteLine((condicion ? "  ✓ " : "  ✗ FALLO ") + nombre + (detalle == "" ? "" : $"  [{detalle}]"));
            return condicion;
        }

        ok &= Comprobar("carga >= 120 entidades", b.Total >= 120, $"total={b.Total}");
        ok &= Comprobar("sector 'agr' (Agrario) contiene Grupo TRAGSA",
            b.BuscarPorSector("agr").Any(e => e.Nombre.Contains("TRAGSA")));
        ok &= Comprobar("buscar 'agr' a secas = sector agrario",
            b.Buscar("agr").SequenceEqual(b.BuscarPorSector("agr")));
        ok &= Comprobar("sector 'tra' contiene Metro de Madrid y Adif",
            b.BuscarPorSector("tra").Any(e => e.Nombre.Contains("Metro de Madrid")) &&
            b.BuscarPorSector("tra").Any(e => e.Nombre.Contains("Adif")));
        ok &= Comprobar("sector 'ene' contiene ENUSA y sector 'com' contiene Correos",
            b.BuscarPorSector("ene").Any(e => e.Nombre.Contains("ENUSA")) &&
            b.BuscarPorSector("com").Any(e => e.Nombre.Contains("Correos")));
        ok &= Comprobar("sector 'fin' contiene el Instituto de Crédito Oficial",
            b.BuscarPorSector("fin").Any(e => e.Nombre.Contains("Instituto de Crédito Oficial")));
        ok &= Comprobar("los 14 sectores del catálogo tienen entidades",
            CatalogoSectores.Catalogo.All(e => b.BuscarPorSector(e.Codigo).Any()), $"sectores={b.Sectores().Count}");
        ok &= Comprobar("buscar 'metro' encuentra Metro de Madrid",
            b.Buscar("metro").Any(e => e.Nombre.Contains("Metro de Madrid")));
        ok &= Comprobar("buscar sin acentos 'television' encuentra Radio Televisión Madrid",
            b.Buscar("television").Any(e => e.Nombre.Contains("Radio Televisión")));
        ok &= Comprobar("buscar 'canal agua' (multi-palabra)",
            b.Buscar("canal agua").Any(e => e.Nombre.Contains("Canal de Isabel")));
        ok &= Comprobar("buscar por persona 'Jorge Rodrigo'", b.BuscarPorPersona("Jorge Rodrigo").Any());
        ok &= Comprobar("filtro tipo=Fundación > 10", b.Filtrar(b.Todas, "Fundación", "").Count() > 10);
        ok &= Comprobar("al menos 40 con teléfono", b.Todas.Count(e => !string.IsNullOrWhiteSpace(e.Telefono)) >= 40);
        try
        {
            var tmpCsv = Path.GetTempFileName() + ".csv";
            var tmpJson = Path.GetTempFileName() + ".json";
            b.ExportarCsv(tmpCsv, b.Buscar("metro"));
            b.ExportarJson(tmpJson, b.BuscarPorSector("agr"));
            ok &= Comprobar("exportar CSV/JSON con código de sector",
                File.ReadAllText(tmpCsv).Contains("codigo_sector") &&
                File.ReadAllText(tmpJson).Contains("\"codigo_sector\":\"agr\""));
            File.Delete(tmpCsv); File.Delete(tmpJson);
            ok &= Comprobar("idiomas es/en/eu/ast cargan",
                new Idiomas("eu")["buscar"].Contains("Bilatu") && new Idiomas("ast")["titulo"].Contains("Páxines"));
        }
        catch (Exception ex) { ok &= Comprobar("exportar sin excepción", false, ex.Message); }

        Console.WriteLine(ok ? "SELF-TEST: OK ✅" : "SELF-TEST: FALLO ❌");
        return ok;
    }
}
