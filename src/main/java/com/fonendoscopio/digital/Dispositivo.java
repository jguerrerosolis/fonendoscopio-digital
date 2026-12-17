package com.fonendoscopio.digital;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Dispositivo {

    public static final int BATERIA_MINIMA = 20;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;
    private int nivelBateria;   // Porcentaje, de 0 a 100
    private boolean conectado;

    public Dispositivo() {
    }

    public Dispositivo(String modelo, int nivelBateria, boolean conectado) {
        this.modelo = modelo;
        this.nivelBateria = nivelBateria;
        this.conectado = conectado;
    }

    // La bateria es baja si esta por debajo del 20 %
    public boolean bateriaBaja() {
        return nivelBateria < BATERIA_MINIMA;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getNivelBateria() { return nivelBateria; }
    public void setNivelBateria(int nivelBateria) { this.nivelBateria = nivelBateria; }

    public boolean isConectado() { return conectado; }
    public void setConectado(boolean conectado) { this.conectado = conectado; }
}
