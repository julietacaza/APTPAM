package com.example.trabajos;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GestorFormularios {
    private static GestorFormularios instancia;
    private List<Formulario> formularios;

    private GestorFormularios() {
        formularios = new ArrayList<>();
    }

    public static GestorFormularios getInstancia() {
        if (instancia == null) {
            instancia = new GestorFormularios();
        }
        return instancia;
    }

    public void guardarFormulario(Formulario formulario) {
        formularios.add(formulario);
        System.out.println("Formulario guardado: " + formulario.getTitulo() + " - Empresa: " + formulario.getEmailEmpresa());
    }

    public List<Formulario> getFormularios() {
        return new ArrayList<>(formularios);
    }

    public List<Formulario> getFormulariosPorEmpresa(String emailEmpresa) {
        return formularios.stream()
                .filter(formulario -> emailEmpresa.equals(formulario.getEmailEmpresa()))
                .collect(Collectors.toList());
    }

    public void eliminarFormulario(Formulario formulario) {
        formularios.remove(formulario);
    }
}