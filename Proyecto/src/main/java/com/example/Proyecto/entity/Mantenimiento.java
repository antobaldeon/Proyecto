package com.example.Proyecto.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "TBL_MANTENIMIENTO")
public class Mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "FECHA", nullable = false)
    private LocalDate fecha;

    @Column(name = "OBSERVACIONES")
    private String observaciones;

    @Column(name = "PROXIMO_MANT")
    private LocalDate proximoMant;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "TALLER_ID")
    private Taller taller;

}
