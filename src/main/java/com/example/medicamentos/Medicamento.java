package com.example.medicamentos;

import java.util.List;

public class Medicamento {
    private String nombre;
    private List<String> comercial;
    private List<String> via;
    private String dosis;
    private List<String> indicaciones;
    private List<String> contraindicaciones;
    private List<String> efectosAdversos;
    private List<String> cuidadosEnfermeria;

    public Medicamento(String nombre, List<String> comercial, List<String> via, String dosis, List<String> indicaciones, List<String> contraindicaciones, List<String> efectosAdversos, List<String> cuidadosEnfermeria) {
        this.nombre = nombre;
        this.comercial = comercial;
        this.via = via;
        this.dosis = dosis;
        this.indicaciones = indicaciones;
        this.contraindicaciones = contraindicaciones;
        this.efectosAdversos = efectosAdversos;
        this.cuidadosEnfermeria = cuidadosEnfermeria;
    }

    public String getNombre() {
        return nombre;
    }

    public List<String> getComercial() {
        return comercial;
    }

    public List<String> getVia() {
        return via;
    }

    public String getDosis() {
        return dosis;
    }

    public List<String> getIndicaciones() {
        return indicaciones;
    }

    public List<String> getContraindicaciones() {
        return contraindicaciones;
    }

    public List<String> getEfectosAdversos() {
        return efectosAdversos;
    }

    public List<String> getCuidadosEnfermeria() {
        return cuidadosEnfermeria;
    }
}
