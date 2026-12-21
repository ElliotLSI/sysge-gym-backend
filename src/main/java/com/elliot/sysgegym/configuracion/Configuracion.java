package com.elliot.sysgegym.configuracion;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "configuraciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Configuracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "clave", nullable = false, unique = true, length = 60)
    private String clave;

    @Column(name = "valor", nullable = false, length = 100)
    private String valor;

    @Column(length = 200)
    private String descripcion;
}
