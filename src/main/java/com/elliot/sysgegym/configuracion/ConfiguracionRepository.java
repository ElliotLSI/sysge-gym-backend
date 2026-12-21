package com.elliot.sysgegym.configuracion;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ConfiguracionRepository extends JpaRepository<Configuracion, Long> {

    // Para buscar un parámetro por su nombre (ej: findByClave("DIAS_GRACIA"))
    Optional<Configuracion> findByClave(String clave);
}
