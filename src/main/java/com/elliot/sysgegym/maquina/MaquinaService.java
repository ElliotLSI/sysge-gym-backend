package com.elliot.sysgegym.maquina;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class MaquinaService {

    private final MaquinaRepository maquinaRepository;

    public MaquinaService(MaquinaRepository maquinaRepository) {
        this.maquinaRepository = maquinaRepository;
    }

    public List<Maquina> listarTodas() {
        return maquinaRepository.findAll();
    }

    public List<Maquina> listarPorEstado(EstadoMaquina estado) {
        return maquinaRepository.findByEstado(estado);
    }

    public Maquina buscarPorId(Long id) {
        return maquinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Máquina no encontrada con id: " + id));
    }

    public Maquina crear(Maquina maquina) {
        if (maquina.getEstado() == null) {
            maquina.setEstado(EstadoMaquina.FUNCIONANDO);
        }
        return maquinaRepository.save(maquina);
    }

    public Maquina actualizarEstado(Long id, EstadoMaquina nuevoEstado, String observaciones) {
        Maquina maquina = buscarPorId(id);
        maquina.setEstado(nuevoEstado);
        maquina.setObservaciones(observaciones);
        if (nuevoEstado == EstadoMaquina.FUNCIONANDO) {
            maquina.setFechaUltimoMantenimiento(LocalDate.now());
        }
        return maquinaRepository.save(maquina);
    }

    public void eliminar(Long id) {
        maquinaRepository.deleteById(id);
    }
}
