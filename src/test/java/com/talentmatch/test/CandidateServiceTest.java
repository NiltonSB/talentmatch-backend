package com.talentmatch.test;

import com.talentmatch.model.Candidate;
import com.talentmatch.service.CandidateService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CandidateServiceTest {

    private final CandidateService service = new CandidateService();

    @Test
    public void testFiltroCandidatosPorHabilidadYPrueba() {
        List<Candidate> candidatos = List.of(
                new Candidate("1", "Ana", List.of("Java", "SQL"), 85, 3, "empresaA"),
                new Candidate("2", "Luis", List.of("Python"), 90, 5, "empresaA"),
                new Candidate("3", "Sara", List.of("Java"), 70, 1, "empresaA")
        );

        List<Candidate> filtrados = service.filtrarCandidatos(
                candidatos, "Java", 80, 2, "empresaA"
        );

        assertEquals(1, filtrados.size());
        assertEquals("Ana", filtrados.get(0).getNombre());
    }

    @Test
    public void testFiltroTenantCorrecto() {
        List<Candidate> candidatos = List.of(
                new Candidate("1", "Ana", List.of("Java"), 90, 4, "empresaA"),
                new Candidate("2", "Mario", List.of("Java"), 90, 4, "empresaB")
        );

        List<Candidate> filtrados = service.filtrarCandidatos(
                candidatos, "Java", 80, 2, "empresaA"
        );

        assertEquals(1, filtrados.size());
        assertEquals("Ana", filtrados.get(0).getNombre());
    }

    @Test
    public void testCuandoNoHayCandidatosQueCumplan() {
        List<Candidate> candidatos = List.of(
                new Candidate("1", "Ana", List.of("Java"), 60, 1, "empresaA")
        );

        List<Candidate> filtrados = service.filtrarCandidatos(
                candidatos, "Java", 80, 2, "empresaA"
        );

        assertTrue(filtrados.isEmpty());
    }
}
