package com.elliot.sysgegym.plan;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<Plan> listarActivos() {
        return planRepository.findByActivoTrue();
    }

    public List<Plan> listarTodos() {
        return planRepository.findAll();
    }

    public Plan buscarPorId(Long id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan no encontrado con id: " + id));
    }

    public Plan crear(Plan plan) {
        plan.setActivo(true);
        return planRepository.save(plan);
    }

    public Plan actualizar(Long id, Plan datos) {
        Plan plan = buscarPorId(id);
        plan.setNombre(datos.getNombre());
        plan.setPrecio(datos.getPrecio());
        plan.setDuracionMeses(datos.getDuracionMeses());
        plan.setEsPaseLibre(datos.getEsPaseLibre());
        plan.setActivo(datos.getActivo());
        return planRepository.save(plan);
    }

    public void desactivar(Long id) {
        Plan plan = buscarPorId(id);
        plan.setActivo(false);
        planRepository.save(plan);
    }
}
