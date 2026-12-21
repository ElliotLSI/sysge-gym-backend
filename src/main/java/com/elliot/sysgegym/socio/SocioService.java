package com.elliot.sysgegym.socio;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class SocioService {

    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    public List<Socio> listarTodos() {
        return socioRepository.findAll();
    }

    public List<Socio> listarActivos() {
        return socioRepository.findByActivo(true);
    }

    public Socio buscarPorId(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Socio no encontrado con id: " + id));
    }

    public Socio buscarPorDni(String dni) {
        return socioRepository.findByDni(dni)
                .orElseThrow(() -> new RuntimeException("No existe un socio con DNI: " + dni));
    }

    public Socio buscarPorCodigoQr(String codigoQr) {
        return socioRepository.findByCodigoQr(codigoQr)
                .orElseThrow(() -> new RuntimeException("QR inválido o socio no encontrado"));
    }

    public Socio crear(Socio socio) {
        if (socioRepository.existsByDni(socio.getDni())) {
            throw new RuntimeException("Ya existe un socio registrado con el DNI: " + socio.getDni());
        }
        socio.setFechaAlta(LocalDate.now());
        socio.setActivo(true);
        if (socio.getCodigoQr() == null || socio.getCodigoQr().isBlank()) {
            socio.setCodigoQr("GYM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        return socioRepository.save(socio);
    }

    public Socio actualizar(Long id, Socio datos) {
        Socio socio = buscarPorId(id);
        socio.setNombre(datos.getNombre());
        socio.setApellido(datos.getApellido());
        socio.setTelefono(datos.getTelefono());
        socio.setActivo(datos.getActivo());
        return socioRepository.save(socio);
    }

    public void desactivar(Long id) {
        Socio socio = buscarPorId(id);
        socio.setActivo(false);
        socioRepository.save(socio);
    }
}
