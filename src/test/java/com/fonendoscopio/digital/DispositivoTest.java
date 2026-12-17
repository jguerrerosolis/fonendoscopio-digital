package com.fonendoscopio.digital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DispositivoTest {

    @Test
    @DisplayName("El constructor con parámetros asigna los campos y una bateria baja se detecta como tal")
    void constructor_BateriaBaja_AsignaLosCamposYBateriaBaja() {
        // Arrange

        // Act
        Dispositivo dispositivo = new Dispositivo("FD-100", Dispositivo.BATERIA_MINIMA - 1, true);

        // Assert
        assertNull(dispositivo.getId());
        assertEquals("FD-100", dispositivo.getModelo());
        assertEquals(19, dispositivo.getNivelBateria());
        assertTrue(dispositivo.isConectado());
        assertTrue(dispositivo.bateriaBaja());
    }

    @Test
    @DisplayName("Los setters guardan los valores y los getters los devuelven")
    void setters_ValoresValidos_GettersDevuelvenLosValores() {
        // Arrange
        Dispositivo dispositivo = new Dispositivo();

        // Act
        dispositivo.setId(2L);
        dispositivo.setModelo("FD-200");
        dispositivo.setNivelBateria(55);
        dispositivo.setConectado(true);

        // Assert
        assertEquals(2L, dispositivo.getId());
        assertEquals("FD-200", dispositivo.getModelo());
        assertEquals(55, dispositivo.getNivelBateria());
        assertTrue(dispositivo.isConectado());
    }
}
