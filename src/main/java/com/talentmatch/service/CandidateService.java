package com.talentmatch.service;

import com.talentmatch.model.Candidate;
import java.util.List;
import java.util.stream.Collectors;

public class CandidateService {

    public List<Candidate> filtrarCandidatos(
            List<Candidate> candidatos,
            String habilidad,
            int puntajeMinimo,
            int experienciaMinima,
            String tenantId) {

        return candidatos.stream()
                .filter(c -> c.getEmpresaTenant().equals(tenantId))
                .filter(c -> c.getHabilidades().contains(habilidad))
                .filter(c -> c.getPuntajePrueba() >= puntajeMinimo)
                .filter(c -> c.getExperienciaAnios() >= experienciaMinima)
                .collect(Collectors.toList());
    }
}
