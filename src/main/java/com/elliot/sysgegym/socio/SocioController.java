package com.elliot.sysgegym.socio;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final SocioService socioService;

    public SocioController(SocioService socioService) {
        this.socioService = socioService;
    }

    @GetMapping
    public ResponseEntity<List<Socio>> listar(@RequestParam(defaultValue = "true") boolean soloActivos) {
        if (soloActivos) {
            return ResponseEntity.ok(socioService.listarActivos());
        }
        return ResponseEntity.ok(socioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Socio> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(socioService.buscarPorId(id));
    }

    @GetMapping("/dni/{dni}")
    public ResponseEntity<Socio> buscarPorDni(@PathVariable String dni) {
        return ResponseEntity.ok(socioService.buscarPorDni(dni));
    }

    @GetMapping("/qr/{codigoQr}")
    public ResponseEntity<Socio> buscarPorQr(@PathVariable String codigoQr) {
        return ResponseEntity.ok(socioService.buscarPorCodigoQr(codigoQr));
    }

    @PostMapping
    public ResponseEntity<Socio> crear(@RequestBody Socio socio) {
        return ResponseEntity.status(HttpStatus.CREATED).body(socioService.crear(socio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Socio> actualizar(@PathVariable Long id, @RequestBody Socio datos) {
        return ResponseEntity.ok(socioService.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        socioService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
