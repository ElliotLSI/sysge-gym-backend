package com.elliot.sysgegym.maquina;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaquinaRepository extends JpaRepository<Maquina, Long> {

    // Para filtrar en el dashboard qué máquinas requieren mantenimiento o están fuera de servicio
    List<Maquina> findByEstado(EstadoMaquina estado);
}
