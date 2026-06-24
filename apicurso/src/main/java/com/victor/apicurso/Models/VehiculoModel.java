package com.victor.apicurso.Models;

public class VehiculoModel {
    private String marca;
    private String modelo;
    private int year;
    private int numeroRuedas;

    // Constructor vacío (¡El que te pidió tu profesor para Java!)
    public VehiculoModel() {
    }

    // Constructor con parámetros
    public VehiculoModel(String marca, String modelo, int year, int numeroRuedas) {
        this.marca = marca;
        this.modelo = modelo;
        this.year = year;
        this.numeroRuedas = numeroRuedas;
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getNumeroRuedas() { return numeroRuedas; }
    public void setNumeroRuedas(int numeroRuedas) { this.numeroRuedas = numeroRuedas; }
}