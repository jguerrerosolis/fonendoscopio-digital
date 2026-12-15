package com.fonendoscopio.digital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MedicionTest {

    @Test
    @DisplayName("El constructor vacío deja los campos con sus valores por defecto")
    void constructorVacio_SinParametros_CamposPorDefecto() {
        // Arrange

        // Act
        Medicion medicion = new Medicion();

        // Assert
        assertNull(medicion.getId());
        assertNull(medicion.getPaciente());
        assertNull(medicion.getPerfilUso());
        assertEquals(0, medicion.getFrecuenciaCardiaca());
        assertEquals(0.0, medicion.getExpansionToracica());
        assertNull(medicion.getCalidadTecnica());
    }

    @Test
    @DisplayName("El constructor con parámetros asigna todos los campos y deja el id sin asignar")
    void constructor_ParametrosValidos_AsignaLosCampos() {
        // Arrange
        String paciente = "Ana";
        String perfilUso = "General";
        int frecuenciaCardiaca = 72;
        double expansionToracica = 1.5;
        String calidadTecnica = "Aceptable";

        // Act
        Medicion medicion = new Medicion(paciente, perfilUso, frecuenciaCardiaca, expansionToracica, calidadTecnica);

        // Assert
        assertNull(medicion.getId());
        assertEquals("Ana", medicion.getPaciente());
        assertEquals("General", medicion.getPerfilUso());
        assertEquals(72, medicion.getFrecuenciaCardiaca());
        assertEquals(1.5, medicion.getExpansionToracica());
        assertEquals("Aceptable", medicion.getCalidadTecnica());
    }

    @Test
    @DisplayName("Los setters guardan los valores y los getters los devuelven")
    void setters_ValoresValidos_GettersDevuelvenLosValores() {
        // Arrange
        Medicion medicion = new Medicion();

        // Act
        medicion.setId(10L);
        medicion.setPaciente("Luis");
        medicion.setPerfilUso("Deportista");
        medicion.setFrecuenciaCardiaca(55);
        medicion.setExpansionToracica(2.75);
        medicion.setCalidadTecnica("Dudosa");

        // Assert
        assertEquals(10L, medicion.getId());
        assertEquals("Luis", medicion.getPaciente());
        assertEquals("Deportista", medicion.getPerfilUso());
        assertEquals(55, medicion.getFrecuenciaCardiaca());
        assertEquals(2.75, medicion.getExpansionToracica());
        assertEquals("Dudosa", medicion.getCalidadTecnica());
    }
}