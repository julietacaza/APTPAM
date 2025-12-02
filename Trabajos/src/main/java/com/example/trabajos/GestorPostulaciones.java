package com.example.trabajos;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GestorPostulaciones {
    private static GestorPostulaciones instancia;
    private List<Postulacion> postulaciones;

    private GestorPostulaciones() {
        postulaciones = new ArrayList<>();
    }

    public static GestorPostulaciones getInstancia() {
        if (instancia == null) {
            instancia = new GestorPostulaciones();
        }
        return instancia;
    }

    public void agregarPostulacion(Postulacion postulacion) {
        postulaciones.add(postulacion);
        System.out.println("Postulación agregada: " + postulacion.getTrabajador().getNombre() + " para " + postulacion.getFormulario().getPuesto() + " - Estado: " + postulacion.getEstado());
    }

    public List<Postulacion> getPostulacionesPorFormulario(Formulario formulario) {
        return postulaciones.stream().filter(p -> p.getFormulario().equals(formulario)).collect(Collectors.toList());
    }

    public List<Postulacion> getPostulacionesPorTrabajador(Trabajador trabajador) {
        return postulaciones.stream().filter(p -> p.getTrabajador().equals(trabajador)).collect(Collectors.toList());
    }

    public List<Postulacion> getPostulacionesAceptadasPorTrabajador(Trabajador trabajador) {
        return postulaciones.stream().filter(p -> p.getTrabajador().equals(trabajador) && "ACEPTADO".equals(p.getEstado())).collect(Collectors.toList());
    }

    public boolean estaPostulado(String emailTrabajador, Formulario formulario) {
        return postulaciones.stream().anyMatch(p -> p.getTrabajador().getEmail().equals(emailTrabajador) && p.getFormulario().equals(formulario));
    }

    public Postulacion getPostulacion(String emailTrabajador, Formulario formulario) {
        return postulaciones.stream().filter(p -> p.getTrabajador().getEmail().equals(emailTrabajador) && p.getFormulario().equals(formulario)).findFirst().orElse(null);
    }

    public List<Postulacion> getPostulaciones() {
        return new ArrayList<>(postulaciones);
    }

    public void actualizarEstadoPostulacion(Postulacion postulacion, String nuevoEstado) {
        postulacion.setEstado(nuevoEstado);
        System.out.println("Estado actualizado: " + postulacion.getTrabajador().getNombre() + " - " + postulacion.getFormulario().getPuesto() + " -> " + nuevoEstado);
    }

    public void actualizarNotaEmpresa(Postulacion postulacion, String nota) {
        postulacion.setNotaEmpresa(nota);
        System.out.println("Nota actualizada para: " + postulacion.getTrabajador().getNombre() + " - " + postulacion.getFormulario().getPuesto());
    }

    public int getTotalPostulaciones() {
        return postulaciones.size();
    }

    public int getPostulacionesPendientes() {
        return (int) postulaciones.stream().filter(p -> "PENDIENTE".equals(p.getEstado())).count();
    }

    public int getPostulacionesAceptadas() {
        return (int) postulaciones.stream().filter(p -> "ACEPTADO".equals(p.getEstado())).count();
    }

    public int getPostulacionesRechazadas() {
        return (int) postulaciones.stream().filter(p -> "RECHAZADO".equals(p.getEstado())).count();
    }
}