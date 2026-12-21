package com.elliot.sysgegym.plan;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    // Para mostrar en el dashboard solo los planes disponibles actualmente
    List<Plan> findByActivoTrue();
}
