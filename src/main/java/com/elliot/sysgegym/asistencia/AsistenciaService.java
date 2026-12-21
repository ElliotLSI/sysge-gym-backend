package com.elliot.sysgegym.asistencia;

import com.elliot.sysgegym.configuracion.ConfiguracionService;
import com.elliot.sysgegym.membresia.EstadoMembresia;
import com.elliot.sysgegym.membresia.Membresia;
import com.elliot.sysgegym.membresia.MembresiaService;
import com.elliot.sysgegym.socio.Socio;
import com.elliot.sysgegym.socio.SocioService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;
    private final SocioService socioService;
    private final MembresiaService membresiaService;
    private final ConfiguracionService configuracionService;

    public AsistenciaService(AsistenciaRepository asistenciaRepository,
                             SocioService socioService,
                             MembresiaService membresiaService,
                             ConfiguracionService configuracionService) {
        this.asistenciaRepository = asistenciaRepository;
        this.socioService = socioService;
        this.membresiaService = membresiaService;
        this.configuracionService = configuracionService;
    }

    public Asistencia registrarPorDni(String dni) {
        Socio socio = socioService.buscarPorDni(dni);
        return evaluarYRegistrar(socio);
    }

    public Asistencia registrarPorQr(String codigoQr) {
        Socio socio = socioService.buscarPorCodigoQr(codigoQr);
        return evaluarYRegistrar(socio);
    }

    private Asistencia evaluarYRegistrar(Socio socio) {
        LocalDate hoy = LocalDate.now();
        int diasGracia = configuracionService.obtenerDiasGracia();
        Optional<Membresia> ultimaOpt = membresiaService.obtenerUltimaPorSocio(socio.getId());

        ResultadoAsistencia resultado;
        String observacion;

        if (ultimaOpt.isEmpty() || ultimaOpt.get().getEstado() == EstadoMembresia.CANCELADA) {
            resultado = ResultadoAsistencia.VENCIDA;
            observacion = "Sin membresía activa registrada";
        } else {
            Membresia ultima = ultimaOpt.get();
            LocalDate vencimiento = ultima.getFechaVencimiento();

            if (!hoy.isAfter(vencimiento)) {
                resultado = ResultadoAsistencia.AL_DIA;
                observacion = "Cuota al día (vence el " + vencimiento + ")";
            } else {
                long diasAtraso = ChronoUnit.DAYS.between(vencimiento, hoy);
                if (diasAtraso <= diasGracia) {
                    resultado = ResultadoAsistencia.EN_GRACIA;
                    observacion = "Vencida hace " + diasAtraso + " día(s) — dentro de días de gracia";
                } else {
                    resultado = ResultadoAsistencia.VENCIDA;
                    observacion = "Cuota vencida hace " + diasAtraso + " día(s)";
                }
            }
        }

        Asistencia asistencia = new Asistencia();
        asistencia.setSocio(socio);
        asistencia.setFechaHora(LocalDateTime.now());
        asistencia.setResultado(resultado);
        asistencia.setObservacion(observacion);

        return asistenciaRepository.save(asistencia);
    }

    public List<Asistencia> listarPorSocio(Long socioId) {
        return asistenciaRepository.findBySocioIdOrderByFechaHoraDesc(socioId);
    }

    public List<Asistencia> listarDeHoy() {
        LocalDateTime inicioDia = LocalDate.now().atStartOfDay();
        LocalDateTime finDia = inicioDia.plusDays(1).minusNanos(1);
        return asistenciaRepository.findByFechaHoraBetween(inicioDia, finDia);
    }
}
