package com.api.atas_reuniao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Table(name = "sugestao_revisao")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SugestaoRevisao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String texto;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ata_id", nullable = false)
    private Ata ata;

    @ManyToOne(optional = false)
    @JoinColumn(name = "revisor_id", nullable = false)
    private Funcionario revisor;
}