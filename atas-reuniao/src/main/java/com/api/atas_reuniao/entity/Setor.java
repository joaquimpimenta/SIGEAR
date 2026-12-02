package com.api.atas_reuniao.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigInteger;

@Table(name = "setor")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Setor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private BigInteger id;

    @NotBlank
    @Size(max = 10)
    @Column(name = "sigla", length = 10, nullable = false)
    private String sigla;

    @NotBlank
    @Size(max = 10)
    @Column(name = "nome", length = 250, nullable = false)
    private String nome;

    @Column(nullable = false)
    private boolean ativo = true;
}
