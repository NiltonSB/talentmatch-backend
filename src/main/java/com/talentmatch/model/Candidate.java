package com.talentmatch.model;

import java.util.List;

public class Candidate {
    private String id;
    private String nombre;
    private List<String> habilidades;
    private int puntajePrueba;
    private int experienciaAnios;
    private String empresaTenant;

    public Candidate(String id, String nombre, List<String> habilidades, int puntajePrueba,
                     int experienciaAnios, String empresaTenant) {
        this.id = id;
        this.nombre = nombre;
        this.habilidades = habilidades;
        this.puntajePrueba = puntajePrueba;
        this.experienciaAnios = experienciaAnios;
        this.empresaTenant = empresaTenant;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public List<String> getHabilidades() { return habilidades; }
    public int getPuntajePrueba() { return puntajePrueba; }
    public int getExperienciaAnios() { return experienciaAnios; }
    public String getEmpresaTenant() { return empresaTenant; }
}
