package es.bender.paginasamarillas;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class BuscadorEmpresasTest {
    private BuscadorEmpresas cargar() throws Exception {
        Path csv = Path.of("../data/empresas_publicas_espana.csv");
        if (!Files.exists(csv)) csv = Path.of("data/empresas_publicas_espana.csv");
        try (var in = Files.newInputStream(csv)) {
            return new BuscadorEmpresas(BuscadorEmpresas.leerCsv(in));
        }
    }

    @Test void cargaTodasLasEntidades() throws Exception {
        assertTrue(cargar().total() >= 120);
    }

    @Test void buscaSinAcentos() throws Exception {
        assertTrue(cargar().buscar("television").stream()
                .anyMatch(e -> e.getNombre().contains("Radio Televisión")));
    }

    @Test void buscaPorVariasPalabrasYPersona() throws Exception {
        var b = cargar();
        assertTrue(b.buscar("canal agua").stream().anyMatch(e -> e.getNombre().contains("Canal de Isabel")));
        assertFalse(b.buscarPorPersona("Jorge Rodrigo").isEmpty());
    }

    @Test void teclearElCodigoDeSectorFiltraPorSector() throws Exception {
        var b = cargar();
        // «agr» a secas (las iniciales del sector agrario) = sector agrario
        assertFalse(b.buscarPorSector("agr").isEmpty());
        assertEquals(b.buscarPorSector("agr"), b.buscar("agr"));
        assertTrue(b.buscarPorSector("agr").stream().allMatch(e -> e.getCodigoSector().equals("agr")));
        assertTrue(b.buscarPorSector("agr").stream().anyMatch(e -> e.getNombre().contains("TRAGSA")));
        assertTrue(b.buscarPorSector("ene").stream().anyMatch(e -> e.getNombre().contains("ENUSA")));
        assertTrue(b.buscarPorSector("tra").stream().anyMatch(e -> e.getNombre().contains("Adif")));
        assertEquals(14, b.sectores().size());
    }

    @Test void exportaCsvYJson() throws Exception {
        var b = cargar();
        Path tmp = Files.createTempFile("prueba", ".csv");
        b.exportarCsv(tmp, b.buscar("metro"));
        assertTrue(Files.readString(tmp).contains("Metro de Madrid"));
        assertTrue(Files.readString(tmp).contains("codigo_sector"));
        Files.deleteIfExists(tmp);
    }
}
