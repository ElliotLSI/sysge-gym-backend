package com.elliot.sysgegym.configuracion;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/configuraciones")
public class ConfiguracionController {

    private final ConfiguracionService configuracionService;

    public ConfiguracionController(ConfiguracionService configuracionService) {
        this.configuracionService = configuracionService;
    }

    @GetMapping
    public ResponseEntity<List<Configuracion>> listarTodas() {
        return ResponseEntity.ok(configuracionService.listarTodas());
    }

    @PutMapping("/{clave}")
    public ResponseEntity<Configuracion> guardarOActualizar(
            @PathVariable String clave,
            @RequestParam String valor,
            @RequestParam(required = false) String descripcion) {
        Configuracion config = configuracionService.guardarOActualizar(clave, valor, descripcion);
        return ResponseEntity.ok(config);
    }
}
s