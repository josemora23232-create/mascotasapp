package com.josedavid.mascotasapp.models;

import java.util.List;

public class Dueno {

    private String nombre;
    private int edad;
    private String ciudad;

    // Lista de mascotas
    private List<Mascota> listaMascotas;

    public Dueno(String nombre, int edad, String ciudad, List<Mascota> listaMascotas) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.listaMascotas = listaMascotas;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public List<Mascota> getListaMascotas() {
        return listaMascotas;
    }
}