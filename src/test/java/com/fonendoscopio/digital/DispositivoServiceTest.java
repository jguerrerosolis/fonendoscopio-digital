package com.fonendoscopio.digital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DispositivoServiceTest {

    @Mock
    private DispositivoRepository dispositivoRepository;

    @Mock
    private AlertaRepository alertaRepository;

    @InjectMocks
    private DispositivoService dispositivoService;

    @Test
    @DisplayName("Comprueba que se pueden obtener todos los dispositivos")
    void getAllDispositivos_HayDispositivos_DevuelveLaLista() {
        // Arrange
        List<Dispositivo> dispositivos = List.of(new Dispositivo("FD-100", 80, true), new Dispositivo("FD-200", 50, false));
        when(dispositivoRepository.findAll()).thenReturn(dispositivos);

        // Act
        List<Dispositivo> result = dispositivoService.getAllDispositivos();

        // Assert
        assertEquals(2, result.size());
        verify(dispositivoRepository).findAll();
    }

    @Test
    @DisplayName("Comprueba que se obtiene el dispositivo cuando el id existe")
    void getDispositivo_IdExiste_DevuelveElDispositivo() {
        // Arrange
        Dispositivo dispositivo = new Dispositivo("FD-100", 80, true);
        when(dispositivoRepository.findById(1L)).thenReturn(Optional.of(dispositivo));

        // Act
        Dispositivo result = dispositivoService.getDispositivo(1L);

        // Assert
        assertEquals(dispositivo, result);
    }

    @Test
    @DisplayName("Comprueba que se guarda un dispositivo válido")
    void saveDispositivo_DispositivoValido_DevuelveElDispositivoGuardado() {
        // Arrange
        Dispositivo nuevo = new Dispositivo("FD-100", 80, true);
        when(dispositivoRepository.saveAndFlush(nuevo)).thenReturn(nuevo);

        // Act
        Dispositivo result = dispositivoService.saveDispositivo(nuevo);

        // Assert
        assertEquals(nuevo, result);
        verify(dispositivoRepository).saveAndFlush(nuevo);
    }

    @Test
    @DisplayName("Comprueba que no se guarda un dispositivo con modelo en blanco")
    void saveDispositivo_ModeloEnBlanco_LanzaExcepcion() {
        // Arrange
        Dispositivo dispositivo = new Dispositivo(" ", 80, true);

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> dispositivoService.saveDispositivo(dispositivo));
        verify(dispositivoRepository, never()).saveAndFlush(any(Dispositivo.class));
    }

    @Test
    @DisplayName("Comprueba que no se actualiza la bateria con un nivel fuera de rango")
    void actualizarBateria_NivelFueraDeRango_LanzaExcepcion() {
        // Arrange

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> dispositivoService.actualizarBateria(1L, 150));
        verify(dispositivoRepository, never()).saveAndFlush(any(Dispositivo.class));
        verify(alertaRepository, never()).save(any(Alerta.class));
    }

    @Test
    @DisplayName("Comprueba que se elimina el dispositivo cuando el id existe")
    void deleteDispositivo_IdExiste_EliminaElDispositivo() {
        // Arrange
        Dispositivo dispositivo = new Dispositivo("FD-100", 80, true);
        when(dispositivoRepository.findById(1L)).thenReturn(Optional.of(dispositivo));

        // Act
        dispositivoService.deleteDispositivo(1L);

        // Assert
        verify(dispositivoRepository).delete(dispositivo);
    }

    @Test
    @DisplayName("Comprueba que al actualizar a una bateria baja se genera una alerta de gravedad alta")
    void actualizarBateria_NivelBajo_GeneraAlertaAlta() {
        // Arrange
        Dispositivo dispositivo = new Dispositivo("FD-100", 90, true);
        when(dispositivoRepository.findById(1L)).thenReturn(Optional.of(dispositivo));
        when(dispositivoRepository.saveAndFlush(dispositivo)).thenReturn(dispositivo);
        ArgumentCaptor<Alerta> captor = ArgumentCaptor.forClass(Alerta.class);

        // Act
        dispositivoService.actualizarBateria(1L, 10);

        // Assert
        verify(alertaRepository).save(captor.capture());
        assertEquals("Alta", captor.getValue().getGravedad());
        assertEquals(1L, captor.getValue().getDispositivoId());
        assertTrue(captor.getValue().getMensaje().contains("10"));
    }

    @Test
    @DisplayName("Comprueba que solo se devuelven los dispositivos con bateria baja")
    void getDispositivosConBateriaBaja_HayBajosYNormales_DevuelveSoloLosBajos() {
        // Arrange
        Dispositivo bajo = new Dispositivo("FD-100", 5, true);
        Dispositivo normal = new Dispositivo("FD-200", 70, true);
        when(dispositivoRepository.findAll()).thenReturn(List.of(bajo, normal));

        // Act
        List<Dispositivo> result = dispositivoService.getDispositivosConBateriaBaja();

        // Assert
        assertEquals(1, result.size());
        assertEquals(bajo, result.get(0));
    }

    @Test
    @DisplayName("Comprueba que se devuelve null cuando el id no existe")
    void getDispositivo_IdNoExiste_DevuelveNull() {
        // Arrange
        when(dispositivoRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Dispositivo result = dispositivoService.getDispositivo(99L);

        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Cuando se elimina un dispositivo no existente se lanza una excepción")
    void deleteDispositivo_IdNoExiste_LanzaExcepcion() {
        // Arrange
        when(dispositivoRepository.findById(99L)).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(NoSuchElementException.class, () -> dispositivoService.deleteDispositivo(99L));
        verify(dispositivoRepository, never()).delete(any(Dispositivo.class));
    }

    @Test
    @DisplayName("Comprueba que no se actualiza la bateria de un dispositivo inexistente")
    void actualizarBateria_DispositivoNoExiste_LanzaExcepcion() {
        // Arrange
        when(dispositivoRepository.findById(99L)).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(NoSuchElementException.class, () -> dispositivoService.actualizarBateria(99L, 50));
        verify(alertaRepository, never()).save(any(Alerta.class));
    }
}
