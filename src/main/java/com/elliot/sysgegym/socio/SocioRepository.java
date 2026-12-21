package com.elliot.sysgegym.socio;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SocioRepository extends JpaRepository<Socio, Long> {

    // Para buscar al socio cuando hace check-in por DNI
    Optional<Socio> findByDni(String dni);

    // Para buscar al socio cuando escanea su código QR
    Optional<Socio> findByCodigoQr(String codigoQr);

    // Para listar solo los socios activos (o inactivos)
    List<Socio> findByActivo(Boolean activo);

    // Para validar que no se duplique el DNI al dar de alta
    boolean existsByDni(String dni);
}
