package com.elliot.sysgegym.asistencia;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {

    // Historial de asistencias de un socio (las más nuevas primero)
    List<Asistencia> findBySocioIdOrderByFechaHoraDesc(Long socioId);

    // Asistencias en un rango de fechas (ej: para ver quién vino hoy)
    List<Asistencia> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
}
