package com.example.trabajos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Formulario {
    private String nombreEmpresa;
    private String herramienta;
    private String idiomas;
    private String domicilio;
    private String gmail;
    private String telefono;
    private String puesto;
    private String horario;
    private String sueldo;
    private String nivelEstudio;
    private String experiencia;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private String emailEmpresa;

    public Formulario(String nombreEmpresa, String herramienta, String idiomas,
                      String domicilio, String gmail, String telefono, String puesto,
                      String horario, String sueldo, String nivelEstudio,
                      String experiencia, String descripcion) {
        this.nombreEmpresa = nombreEmpresa;
        this.herramienta = herramienta;
        this.idiomas = idiomas;
        this.domicilio = domicilio;
        this.gmail = gmail;
        this.telefono = telefono;
        this.puesto = puesto;
        this.horario = horario;
        this.sueldo = sueldo;
        this.nivelEstudio = nivelEstudio;
        this.experiencia = experiencia;
        this.descripcion = descripcion;
        this.fechaCreacion = LocalDateTime.now();
    }

    public Formulario(String nombreEmpresa, String herramienta, String idiomas,
                      String domicilio, String gmail, String telefono, String puesto,
                      String horario, String sueldo, String nivelEstudio,
                      String experiencia, String descripcion, String emailEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.herramienta = herramienta;
        this.idiomas = idiomas;
        this.domicilio = domicilio;
        this.gmail = gmail;
        this.telefono = telefono;
        this.puesto = puesto;
        this.horario = horario;
        this.sueldo = sueldo;
        this.nivelEstudio = nivelEstudio;
        this.experiencia = experiencia;
        this.descripcion = descripcion;
        this.fechaCreacion = LocalDateTime.now();
        this.emailEmpresa = emailEmpresa;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa != null ? nombreEmpresa : "No especificado";
    }

    public String getHerramienta() {
        return herramienta != null ? herramienta : "No especificado";
    }

    public String getIdiomas() {
        return idiomas != null ? idiomas : "No especificado";
    }

    public String getDomicilio() {
        return domicilio != null ? domicilio : "No especificado";
    }

    public String getGmail() {
        return gmail != null ? gmail : "No especificado";
    }

    public String getTelefono() {
        return telefono != null ? telefono : "No especificado";
    }

    public String getPuesto() {
        return puesto != null ? puesto : "No especificado";
    }

    public String getHorario() {
        return horario != null ? horario : "No especificado";
    }

    public String getSueldo() {
        return sueldo != null ? sueldo : "No especificado";
    }

    public String getNivelEstudio() {
        return nivelEstudio != null ? nivelEstudio : "No especificado";
    }

    public String getExperiencia() {
        return experiencia != null ? experiencia : "No especificada";
    }

    public String getDescripcion() {
        return descripcion != null ? descripcion : "No hay descripción disponible";
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public String getEmailEmpresa() {
        return emailEmpresa;
    }

    public void setEmailEmpresa(String emailEmpresa) {
        this.emailEmpresa = emailEmpresa;
    }

    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return fechaCreacion.format(formatter);
    }

    public String getTitulo() {
        String empresa = nombreEmpresa != null ? nombreEmpresa : "Empresa no especificada";
        String puestoText = puesto != null ? puesto : "Puesto no especificado";
        return empresa + " - " + puestoText;
    }

    public String getEstadoPostulacion() {
        return "";
    }
}