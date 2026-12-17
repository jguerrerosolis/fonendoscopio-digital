package com.fonendoscopio.digital;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DispositivoService {

    @Autowired
    DispositivoRepository dispositivoRepository;

    @Autowired
    AlertaRepository alertaRepository;

    public List<Dispositivo> getAllDispositivos() {
        return dispositivoRepository.findAll();
    }

    public Dispositivo getDispositivo(Long id) {
        return dispositivoRepository.findById(id).orElse(null);
    }

    // Crea un dispositivo nuevo (sin id) o actualiza uno existente (con id)
    public Dispositivo saveDispositivo(Dispositivo dispositivo) {
        if (dispositivo.getModelo() == null || dispositivo.getModelo().isBlank()) {
            throw new IllegalArgumentException("El modelo del dispositivo es obligatorio");
        }
        comprobarBateria(dispositivo.getNivelBateria());
        return dispositivoRepository.saveAndFlush(dispositivo);
    }

    public void deleteDispositivo(Long id) {
        dispositivoRepository.delete(dispositivoRepository.findById(id).orElseThrow());
    }

    // Actualiza la bateria y, si queda baja, genera una alerta
    public Dispositivo actualizarBateria(Long id, int nivelBateria) {
        comprobarBateria(nivelBateria);
        Dispositivo dispositivo = dispositivoRepository.findById(id).orElseThrow();
        dispositivo.setNivelBateria(nivelBateria);
        Dispositivo guardado = dispositivoRepository.saveAndFlush(dispositivo);
        if (guardado.bateriaBaja()) {
            alertaRepository.save(new Alerta("Bateria baja: " + nivelBateria + " %", "Alta", id));
        }
        return guardado;
    }

    public List<Dispositivo> getDispositivosConBateriaBaja() {
        return dispositivoRepository.findAll().stream().filter(Dispositivo::bateriaBaja).toList();
    }

    private void comprobarBateria(int nivelBateria) {
        if (nivelBateria < 0 || nivelBateria > 100) {
            throw new IllegalArgumentException("La bateria debe estar entre 0 y 100");
        }
    }
}
