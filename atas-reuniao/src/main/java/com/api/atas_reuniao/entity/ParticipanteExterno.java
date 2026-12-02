package com.api.atas_reuniao.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Entity
@Table(name = "participante_externo")
public class ParticipanteExterno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 250)
    @Column(length = 250,nullable = false)
    private String nome;

    @NotBlank
    @Email
    @Size(max = 150)
    @Column(unique = true, length = 150, nullable = false)
    private String email;

    @Size(max = 250)
    @Column(length = 250)
    private String empresa;

}
