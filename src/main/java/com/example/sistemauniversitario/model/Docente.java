package com.example.sistemauniversitario.model;

public class Docente {
    private String nombreDocente;
    private String correoDocente;
    private int edad;
    private Universidad ownedByUniversidad;

    public Docente() {
    }

    public String getNombreDocente() {
        return this.nombreDocente;
    }

    public void setNombreDocente(String nombreDocente) {
        this.nombreDocente = nombreDocente;
    }

    public String getCorreoDocente() {
        return this.correoDocente;
    }

    public void setCorreoDocente(String correoDocente) {
        this.correoDocente = correoDocente;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Universidad getOwnedByUniversidad() {
        return this.ownedByUniversidad;
    }

    public void setOwnedByUniversidad(Universidad ownedByUniversidad) {
        this.ownedByUniversidad = ownedByUniversidad;
    }
}
