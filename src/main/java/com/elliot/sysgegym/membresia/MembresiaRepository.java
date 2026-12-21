package com.elliot.sysgegym.membresia;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MembresiaRepository extends JpaRepository<Membresia, Long> {

    // Trae el historial de cuotas de un socio
    List<Membresia> findBySocioId(Long socioId);

    // Trae la última membresía de un socio (por fecha de vencimiento más reciente)
    // Clave para el check-in: así sabemos si está AL_DIA, EN_GRACIA o VENCIDA
    Optional<Membresia> findFirstBySocioIdOrderByFechaVencimientoDesc(Long socioId);

    // Para filtrar por estado (ej: ver todas las ACTIVAS o VENCIDAS)
    List<Membresia> findByEstado(EstadoMembresia estado);
}
