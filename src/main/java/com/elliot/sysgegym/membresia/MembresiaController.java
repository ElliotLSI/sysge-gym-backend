package com.elliot.sysgegym.membresia;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/membresias")
public class MembresiaController {

    private final MembresiaService membresiaService;

    public MembresiaController(MembresiaService membresiaService) {
        this.membresiaService = membresiaService;
    }

    @GetMapping("/socio/{socioId}")
    public ResponseEntity<List<Membresia>> listarPorSocio(@PathVariable Long socioId) {
        return ResponseEntity.ok(membresiaService.listarPorSocio(socioId));
    }

    @GetMapping("/socio/{socioId}/ultima")
    public ResponseEntity<Membresia> obtenerUltimaPorSocio(@PathVariable Long socioId) {
        return membresiaService.obtenerUltimaPorSocio(socioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Membresia> registrar(
            @RequestParam Long socioId,
            @RequestParam Long planId) {
        Membresia membresia = membresiaService.registrarMembresia(socioId, planId);
        return ResponseEntity.status(HttpStatus.CREATED).body(membresia);
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Membresia> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(membresiaService.cancelar(id));
    }
}
