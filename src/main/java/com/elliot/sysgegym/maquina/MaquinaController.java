package com.elliot.sysgegym.maquina;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maquinas")
public class MaquinaController {

    private final MaquinaService maquinaService;

    public MaquinaController(MaquinaService maquinaService) {
        this.maquinaService = maquinaService;
    }

    @GetMapping
    public ResponseEntity<List<Maquina>> listar(@RequestParam(required = false) EstadoMaquina estado) {
        if (estado != null) {
            return ResponseEntity.ok(maquinaService.listarPorEstado(estado));
        }
        return ResponseEntity.ok(maquinaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maquina> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(maquinaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Maquina> crear(@RequestBody Maquina maquina) {
        return ResponseEntity.status(HttpStatus.CREATED).body(maquinaService.crear(maquina));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Maquina> actualizarEstado(
            @PathVariable Long id,
            @RequestParam EstadoMaquina estado,
            @RequestParam(required = false) String observaciones) {
        return ResponseEntity.ok(maquinaService.actualizarEstado(id, estado, observaciones));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        maquinaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
