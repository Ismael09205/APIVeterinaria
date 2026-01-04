package com.miaplicacion.clinicaVeterinaria.model;

import lombok.Data;

@Data
public class Mascota {
    private String id;
    private String nombre;
    private String especie;
    private int fechaNacimiento;
    private String propietario;

    public Mascota(String id, String nombre, String especie, int fechaNacimiento, String propietario) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.propietario = propietario;
    }
    public int calcularEdad(){
        int edad=2026-fechaNacimiento;
        return edad;
    }
}
