package com.josedavid.mascotasapp.repositories;

import com.josedavid.mascotasapp.models.*;
import java.util.*;

public class DuenoRepository {

    public static List<Dueno> obtenerListaDuenos() {

        List<Dueno> listaDuenos = new ArrayList<>();

        // Mascotas ejemplo
        Mascota m1 = new Mascota("Max", "Perro", 3);
        Mascota m2 = new Mascota("Luna", "Gato", 2);
        Mascota m3 = new Mascota("Rocky", "Perro", 5);
        Mascota m4 = new Mascota("Milo", "Gato", 1);

        // Datoz de dueños
        listaDuenos.add(new Dueno("Carlos", 28, "Medellin", Arrays.asList(m1, m2)));
        listaDuenos.add(new Dueno("Luisa", 22, "Cali", Arrays.asList(m3)));
        listaDuenos.add(new Dueno("Andres", 35, "Bogota", new ArrayList<>()));
        listaDuenos.add(new Dueno("Valentina", 19, "Barranquilla", Arrays.asList(m4)));
        listaDuenos.add(new Dueno("Santiago", 40, "Cartagena", Arrays.asList(m1, m3)));

        // La lista se completa hasta con 20 espacios
        for (int i = 6; i <= 20; i++) {
            listaDuenos.add(new Dueno("Persona" + i, 18 + i, "Ciudad" + i, Arrays.asList(m1)));
        }

        return listaDuenos;
    }
}