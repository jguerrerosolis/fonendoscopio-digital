package com.fonendoscopio.digital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PacienteTest {

    @Test
    @DisplayName("El constructor con parámetros asigna los campos y un perfil de riesgo se detecta como tal")
    void constructor_PerfilDeRiesgo_AsignaLosCamposYEsDeRiesgo() {
        // Arrange

        // Act
        Paciente paciente = new Paciente("Ana", 70, Paciente.PERFIL_RIESGO);

        // Assert
        assertNull(paciente.getId());
        assertEquals("Ana", paciente.getNombre());
        assertEquals(70, paciente.getEdad());
        assertEquals(Paciente.PERFIL_RIESGO, paciente.getPerfilUso());
        assertTrue(paciente.esDeRiesgo());
    }

    @Test
    @DisplayName("Los setters guardan los valores y los getters los devuelven")
    void setters_ValoresValidos_GettersDevuelvenLosValores() {
        // Arrange
        Paciente paciente = new Paciente();

        // Act
        paciente.setId(3L);
        paciente.setNombre("Luis");
        paciente.setEdad(60);
        paciente.setPerfilUso("Deportista");

        // Assert
        assertEquals(3L, paciente.getId());
        assertEquals("Luis", paciente.getNombre());
        assertEquals(60, paciente.getEdad());
        assertEquals("Deportista", paciente.getPerfilUso());
    }
}
