package com.fonendoscopio.digital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AlertaTest {

    @Test
    @DisplayName("El constructor con parámetros asigna los campos y deja el id sin asignar")
    void constructor_ParametrosValidos_AsignaLosCampos() {
        // Arrange

        // Act
        Alerta alerta = new Alerta("Bateria baja", "Alta", 4L);

        // Assert
        assertNull(alerta.getId());
        assertEquals("Bateria baja", alerta.getMensaje());
        assertEquals("Alta", alerta.getGravedad());
        assertEquals(4L, alerta.getDispositivoId());
    }

    @Test
    @DisplayName("Los setters guardan los valores y los getters los devuelven")
    void setters_ValoresValidos_GettersDevuelvenLosValores() {
        // Arrange
        Alerta alerta = new Alerta();

        // Act
        alerta.setId(9L);
        alerta.setMensaje("Dispositivo desconectado");
        alerta.setGravedad("Media");
        alerta.setDispositivoId(7L);

        // Assert
        assertEquals(9L, alerta.getId());
        assertEquals("Dispositivo desconectado", alerta.getMensaje());
        assertEquals("Media", alerta.getGravedad());
        assertEquals(7L, alerta.getDispositivoId());
    }
}
