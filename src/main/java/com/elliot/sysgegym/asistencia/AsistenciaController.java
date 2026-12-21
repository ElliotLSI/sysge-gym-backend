package com.elliot.sysgegym.asistencia;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaController {

    private final AsistenciaService asistenciaService;

    public AsistenciaController(AsistenciaService asistenciaService) {
        this.asistenciaService = asistenciaService;
    }

    @PostMapping("/check-in/dni/{dni}")
    public ResponseEntity<Asistencia> checkInPorDni(@PathVariable String dni) {
        Asistencia asistencia = asistenciaService.registrarPorDni(dni);
        return ResponseEntity.status(HttpStatus.CREATED).body(asistencia);
    }

    @PostMapping("/check-in/qr/{codigoQr}")
    public ResponseEntity<Asistencia> checkInPorQr(@PathVariable String codigoQr) {
        Asistencia asistencia = asistenciaService.registrarPorQr(codigoQr);
        return ResponseEntity.status(HttpStatus.CREATED).body(asistencia);
    }

    @GetMapping("/socio/{socioId}")
    public ResponseEntity<List<Asistencia>> listarPorSocio(@PathVariable Long socioId) {
        return ResponseEntity.ok(asistenciaService.listarPorSocio(socioId));
    }

    @GetMapping("/hoy")
    public ResponseEntity<List<Asistencia>> listarDeHoy() {
        return ResponseEntity.ok(asistenciaService.listarDeHoy());
    }
}
