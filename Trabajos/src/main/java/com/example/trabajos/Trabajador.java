package com.example.trabajos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Trabajador {
    private String nombre;
    private String email;
    private String password;
    private LocalDate fechaNacimiento;
    private String genero;
    private String nacionalidad;
    private String estadoCivil;
    private String rfc;
    private String curp;
    private String domicilio;
    private String codigoPostal;
    private String telefono;
    private String herramientas;
    private String idiomas;
    private String nivelEstudio;
    private String especialidad;
    private String anosExperiencia;
    private String discapacidad;
    private String experiencia;
    private String habilidades;

    public Trabajador(String nombre, String email, String password,
                      LocalDate fechaNacimiento, String genero, String nacionalidad,
                      String estadoCivil, String rfc, String curp, String domicilio,
                      String codigoPostal, String telefono, String herramientas,
                      String idiomas, String nivelEstudio, String experiencia) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.nacionalidad = nacionalidad;
        this.estadoCivil = estadoCivil;
        this.rfc = rfc;
        this.curp = curp;
        this.domicilio = domicilio;
        this.codigoPostal = codigoPostal;
        this.telefono = telefono;
        this.herramientas = herramientas;
        this.idiomas = idiomas;
        this.nivelEstudio = nivelEstudio;
        this.experiencia = experiencia;
        this.especialidad = "";
        this.anosExperiencia = "";
        this.discapacidad = "";
        this.habilidades = "";
    }

    public Trabajador(String nombre, String email, String password,
                      LocalDate fechaNacimiento, String genero, String nacionalidad,
                      String estadoCivil, String rfc, String curp, String domicilio,
                      String codigoPostal, String telefono, String herramientas,
                      String idiomas, String nivelEstudio, String especialidad,
                      String anosExperiencia, String discapacidad, String experiencia,
                      String habilidades) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.nacionalidad = nacionalidad;
        this.estadoCivil = estadoCivil;
        this.rfc = rfc;
        this.curp = curp;
        this.domicilio = domicilio;
        this.codigoPostal = codigoPostal;
        this.telefono = telefono;
        this.herramientas = herramientas;
        this.idiomas = idiomas;
        this.nivelEstudio = nivelEstudio;
        this.especialidad = especialidad;
        this.anosExperiencia = anosExperiencia;
        this.discapacidad = discapacidad;
        this.experiencia = experiencia;
        this.habilidades = habilidades;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getGenero() { return genero; }
    public String getNacionalidad() { return nacionalidad; }
    public String getEstadoCivil() { return estadoCivil; }
    public String getRfc() { return rfc; }
    public String getCurp() { return curp; }
    public String getDomicilio() { return domicilio; }
    public String getCodigoPostal() { return codigoPostal; }
    public String getTelefono() { return telefono; }
    public String getHerramientas() { return herramientas; }
    public String getIdiomas() { return idiomas; }
    public String getNivelEstudio() { return nivelEstudio; }
    public String getEspecialidad() { return especialidad; }
    public String getAnosExperiencia() { return anosExperiencia; }
    public String getDiscapacidad() { return discapacidad; }
    public String getExperiencia() { return experiencia; }
    public String getHabilidades() { return habilidades; }

    public String getFechaNacimientoFormateada() {
        if (fechaNacimiento != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return fechaNacimiento.format(formatter);
        }
        return "No especificada";
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    public void setCurp(String curp) { this.curp = curp; }
    public void setDomicilio(String domicilio) { this.domicilio = domicilio; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setHerramientas(String herramientas) { this.herramientas = herramientas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }
    public void setNivelEstudio(String nivelEstudio) { this.nivelEstudio = nivelEstudio; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public void setAnosExperiencia(String anosExperiencia) { this.anosExperiencia = anosExperiencia; }
    public void setDiscapacidad(String discapacidad) { this.discapacidad = discapacidad; }
    public void setExperiencia(String experiencia) { this.experiencia = experiencia; }
    public void setHabilidades(String habilidades) { this.habilidades = habilidades; }
}