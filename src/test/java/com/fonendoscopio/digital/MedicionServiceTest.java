package com.fonendoscopio.digital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MedicionServiceTest {

    @Mock
    private MedicionRepository medicionRepository;

    @InjectMocks
    private MedicionService medicionService;

    @Test
    @DisplayName("Comprueba que se pueden obtener todas las mediciones")
    void getAllMediciones_HayMediciones_DevuelveLaLista() {
        // Arrange
        List<Medicion> mediciones = new ArrayList<>();
        mediciones.add(new Medicion("Ana", "General", 72, 1.5, "Aceptable"));
        mediciones.add(new Medicion("Luis", "Deportista", 55, 2.0, "Dudosa"));
        when(medicionRepository.findAll()).thenReturn(mediciones);

        // Act
        List<Medicion> result = medicionService.getAllMediciones();

        // Assert
        assertEquals(2, result.size());
        verify(medicionRepository).findAll();
    }

    @Test
    @DisplayName("Comprueba que si no hay mediciones se obtiene una lista vacía")
    void getAllMediciones_NoHayMediciones_DevuelveListaVacia() {
        // Arrange
        when(medicionRepository.findAll()).thenReturn(new ArrayList<>());

        // Act
        List<Medicion> result = medicionService.getAllMediciones();

        // Assert
        assertEquals(0, result.size());
        verify(medicionRepository).findAll();
    }

    @Test
    @DisplayName("Comprueba que se obtiene la medición cuando el id existe")
    void getMedicion_IdExiste_DevuelveLaMedicion() {
        // Arrange
        Medicion medicion = new Medicion("Ana", "General", 72, 1.5, "Aceptable");
        when(medicionRepository.findById(1L)).thenReturn(Optional.of(medicion));

        // Act
        Medicion result = medicionService.getMedicion(1L);

        // Assert
        assertEquals(medicion, result);
        verify(medicionRepository).findById(1L);
    }

    @Test
    @DisplayName("Comprueba que se devuelve null cuando el id no existe")
    void getMedicion_IdNoExiste_DevuelveNull() {
        // Arrange
        when(medicionRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Medicion result = medicionService.getMedicion(99L);

        // Assert
        assertNull(result);
        verify(medicionRepository).findById(99L);
    }

    @Test
    @DisplayName("Comprueba que se guarda una medición nueva y se devuelve con su id")
    void saveMedicion_MedicionNueva_DevuelveMedicionConId() {
        // Arrange
        Medicion nueva = new Medicion("Ana", "General", 72, 1.5, "Aceptable");
        Medicion guardada = new Medicion("Ana", "General", 72, 1.5, "Aceptable");
        guardada.setId(1L);
        when(medicionRepository.saveAndFlush(nueva)).thenReturn(guardada);

        // Act
        Medicion result = medicionService.saveMedicion(nueva);

        // Assert
        assertEquals(1L, result.getId());
        verify(medicionRepository).saveAndFlush(nueva);
    }

    @Test
    @DisplayName("Comprueba que se actualiza una medición que ya tiene id")
    void saveMedicion_MedicionConId_DevuelveMedicionActualizada() {
        // Arrange
        Medicion existente = new Medicion("Ana", "General", 80, 1.8, "Dudosa");
        existente.setId(5L);
        when(medicionRepository.saveAndFlush(existente)).thenReturn(existente);

        // Act
        Medicion result = medicionService.saveMedicion(existente);

        // Assert
        assertEquals(5L, result.getId());
        assertEquals(80, result.getFrecuenciaCardiaca());
        verify(medicionRepository).saveAndFlush(existente);
    }

    @Test
    @DisplayName("Comprueba que se elimina la medición cuando el id existe")
    void deleteMedicion_IdExiste_EliminaLaMedicion() {
        // Arrange
        Medicion medicion = new Medicion("Ana", "General", 72, 1.5, "Aceptable");
        when(medicionRepository.findById(1L)).thenReturn(Optional.of(medicion));

        // Act
        medicionService.deleteMedicion(1L);

        // Assert
        verify(medicionRepository).findById(1L);
        verify(medicionRepository).delete(medicion);
    }

    @Test
    @DisplayName("Cuando se elimina una medición no existente se devuelve una excepción")
    void deleteMedicion_IdNoExiste_DevuelveExcepcion() {
        // Arrange
        when(medicionRepository.findById(99L)).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(NoSuchElementException.class, () -> {
            medicionService.deleteMedicion(99L);
        });
        verify(medicionRepository, never()).delete(any(Medicion.class));
    }
}