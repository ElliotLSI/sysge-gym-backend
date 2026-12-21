package com.elliot.sysgegym.configuracion;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConfiguracionService {

    private final ConfiguracionRepository configuracionRepository;

    // Inyección de dependencias por constructor
    public ConfiguracionService(ConfiguracionRepository configuracionRepository) {
        this.configuracionRepository = configuracionRepository;
    }

    public List<Configuracion> listarTodas() {
        return configuracionRepository.findAll();
    }

    public String obtenerValor(String clave, String valorPorDefecto) {
        return configuracionRepository.findByClave(clave)
                .map(Configuracion::getValor)
                .orElse(valorPorDefecto);
    }

    public int obtenerDiasGracia() {
        String valor = obtenerValor("DIAS_GRACIA", "3");
        return Integer.parseInt(valor);
    }

    public Configuracion guardarOActualizar(String clave, String valor, String descripcion) {
        Configuracion config = configuracionRepository.findByClave(clave)
                .orElseGet(Configuracion::new);
        config.setClave(clave);
        config.setValor(valor);
        config.setDescripcion(descripcion);
        return configuracionRepository.save(config);
    }
}
