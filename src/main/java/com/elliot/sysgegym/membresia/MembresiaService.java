package com.elliot.sysgegym.membresia;

import com.elliot.sysgegym.plan.Plan;
import com.elliot.sysgegym.plan.PlanService;
import com.elliot.sysgegym.socio.Socio;
import com.elliot.sysgegym.socio.SocioService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MembresiaService {

    private final MembresiaRepository membresiaRepository;
    private final SocioService socioService;
    private final PlanService planService;

    public MembresiaService(MembresiaRepository membresiaRepository,
                            SocioService socioService,
                            PlanService planService) {
        this.membresiaRepository = membresiaRepository;
        this.socioService = socioService;
        this.planService = planService;
    }

    public List<Membresia> listarPorSocio(Long socioId) {
        return membresiaRepository.findBySocioId(socioId);
    }

    public Optional<Membresia> obtenerUltimaPorSocio(Long socioId) {
        return membresiaRepository.findFirstBySocioIdOrderByFechaVencimientoDesc(socioId);
    }

    public Membresia registrarMembresia(Long socioId, Long planId) {
        Socio socio = socioService.buscarPorId(socioId);
        Plan plan = planService.buscarPorId(planId);

        LocalDate inicio = LocalDate.now();
        LocalDate vencimiento = inicio.plusMonths(plan.getDuracionMeses());

        Membresia membresia = new Membresia();
        membresia.setSocio(socio);
        membresia.setPlan(plan);
        membresia.setFechaInicio(inicio);
        membresia.setFechaVencimiento(vencimiento);
        membresia.setMontoPagado(plan.getPrecio());
        membresia.setEstado(EstadoMembresia.ACTIVA);

        return membresiaRepository.save(membresia);
    }

    public Membresia cancelar(Long id) {
        Membresia membresia = membresiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada con id: " + id));
        membresia.setEstado(EstadoMembresia.CANCELADA);
        return membresiaRepository.save(membresia);
    }
}
