package com.fonendoscopio.digital;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Paciente {

    public static final String PERFIL_RIESGO = "Paciente de riesgo";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int edad;
    private String perfilUso;   // Paciente de riesgo, General, Deportista

    public Paciente() {
    }

    public Paciente(String nombre, int edad, String perfilUso) {
        this.nombre = nombre;
        this.edad = edad;
        this.perfilUso = perfilUso;
    }

    // Un paciente es de riesgo si su perfil de uso es "Paciente de riesgo"
    public boolean esDeRiesgo() {
        return PERFIL_RIESGO.equals(perfilUso);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getPerfilUso() { return perfilUso; }
    public void setPerfilUso(String perfilUso) { this.perfilUso = perfilUso; }
}
