package com.api.atas_reuniao.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;

@Table(name = "funcionario")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private BigInteger id;

    @NotBlank
    @Size(max = 250)
    @Column(length = 250, nullable = false)
    private String nome;

    @NotBlank
    @Size(max = 150)
    @Column(unique = true, length = 150, nullable = false)
    private String email;

    @Column(nullable = false)
    private boolean ativo = true;

    @ManyToOne(optional = false)
    @JoinColumn(name = "setor_id", nullable = false)
    private Setor setor;

}
