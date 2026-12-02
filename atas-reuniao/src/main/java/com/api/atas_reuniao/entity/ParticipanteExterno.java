package com.api.atas_reuniao.entity;

import jakarta.persistence.*;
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
    private BigInteger id;

    @NotBlank
    @Size(max = 250)
    @Column(length = 250,nullable = false)
    private String nome;

    @NotBlank
    @Size(max = 150)
    @Column(unique = true, length = 150, nullable = false)
    private String email;

    @NotBlank
    @Size(max = 250)
    @Column(unique = true, length = 250)
    private String empresa;

    @ManyToMany(mappedBy = "participante_externo")
    private Set<Ata> atas = new HashSet<>();

}
