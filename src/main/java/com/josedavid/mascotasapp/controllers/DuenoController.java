package com.josedavid.mascotasapp.controllers;

import com.josedavid.mascotasapp.models.*;
import com.josedavid.mascotasapp.repositories.DuenoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class DuenoController {

    // Se llama la lista desde el repository
    List<Dueno> listaDuenos = DuenoRepository.obtenerListaDuenos();

    // 🔹 PETICIÓN 1: nombres
    @GetMapping("/peticion1")
    public String peticion1(Model model) {

        String nombres = listaDuenos.stream()
                .map(Dueno::getNombre)
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", nombres);
        return "vista";
    }

    // 🔹 PETICIÓN 2: estadísticas de edades de mascotas
    @GetMapping("/peticion2")
    public String peticion2(Model model) {

        IntSummaryStatistics estadisticas = listaDuenos.stream()
                .flatMap(d -> d.getListaMascotas().stream())
                .collect(Collectors.summarizingInt(Mascota::getEdad));

        model.addAttribute("resultado", estadisticas.toString());
        return "vista";
    }

    // 🔹 PETICIÓN 3: nombres de todas las mascotas
    @GetMapping("/peticion3")
    public String peticion3(Model model) {

        List<String> nombresMascotas = listaDuenos.stream()
                .flatMap(d -> d.getListaMascotas().stream())
                .map(Mascota::getNombre)
                .collect(Collectors.toList());

        model.addAttribute("resultado", nombresMascotas);
        return "vista";
    }

    // 🔹 PETICIÓN 4: validaciones
    @GetMapping("/peticion4")
    public String peticion4(Model model) {

        boolean haySinMascotas = listaDuenos.stream()
                .anyMatch(d -> d.getListaMascotas().isEmpty());

        boolean hayConVarias = listaDuenos.stream()
                .anyMatch(d -> d.getListaMascotas().size() > 1);

        boolean ningunoExcedeTres = listaDuenos.stream()
                .noneMatch(d -> d.getListaMascotas().size() > 3);

        model.addAttribute("resultado",
                "Hay dueños sin mascotas: " + haySinMascotas +
                        " | Hay con varias mascotas: " + hayConVarias +
                        " | Ninguno tiene más de 3: " + ningunoExcedeTres);

        return "vista";
    }

    // 🔹 PETICIÓN 5: mascota con mayor edad
    @GetMapping("/peticion5")
    public String peticion5(Model model) {

        Optional<Mascota> mascotaMayor = listaDuenos.stream()
                .flatMap(d -> d.getListaMascotas().stream())
                .max(Comparator.comparingInt(Mascota::getEdad));

        model.addAttribute("resultado", mascotaMayor.orElse(null));
        return "vista";
    }
}