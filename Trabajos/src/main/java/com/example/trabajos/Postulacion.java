package com.example.trabajos;

import java.time.LocalDateTime;

public class Postulacion {
    private Trabajador trabajador;
    private Formulario formulario;
    private LocalDateTime fechaPostulacion;
    private String estado;
    private String notaEmpresa;

    public Postulacion(Trabajador trabajador, Formulario formulario, LocalDateTime fechaPostulacion) {
        this.trabajador = trabajador;
        this.formulario = formulario;
        this.fechaPostulacion = fechaPostulacion;
        this.estado = "PENDIENTE";
        this.notaEmpresa = "";
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public Formulario getFormulario() {
        return formulario;
    }

    public LocalDateTime getFechaPostulacion() {
        return fechaPostulacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNotaEmpresa() {
        return notaEmpresa != null ? notaEmpresa : "";
    }

    public void setNotaEmpresa(String notaEmpresa) {
        this.notaEmpresa = notaEmpresa;
    }

    public String getNombreTrabajador() {
        return trabajador.getNombre();
    }

    public String getEmailTrabajador() {
        return trabajador.getEmail();
    }

    public String getEstadoFormateado() {
        switch (estado) {
            case "ACEPTADO":
                return "✅ Aceptado";
            case "RECHAZADO":
                return "❌ Rechazado";
            default:
                return "⏳ Pendiente";
        }
    }

    public boolean tieneNotaEmpresa() {
        return notaEmpresa != null && !notaEmpresa.trim().isEmpty();
    }
}