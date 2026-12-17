package com.fonendoscopio.digital;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensaje;
    private String gravedad;      // Alta, Media, Baja
    private Long dispositivoId;   // Dispositivo que origina la alerta

    public Alerta() {
    }

    public Alerta(String mensaje, String gravedad, Long dispositivoId) {
        this.mensaje = mensaje;
        this.gravedad = gravedad;
        this.dispositivoId = dispositivoId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getGravedad() { return gravedad; }
    public void setGravedad(String gravedad) { this.gravedad = gravedad; }

    public Long getDispositivoId() { return dispositivoId; }
    public void setDispositivoId(Long dispositivoId) { this.dispositivoId = dispositivoId; }
}
