package com.api.atas_reuniao.entity;

import com.api.atas_reuniao.enums.StatusAta;
import com.api.atas_reuniao.enums.Visibilidade;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ata")
public class Ata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private BigInteger id;

    @NotBlank
    @Size(max = 100)
    @Column(length = 100, nullable = false)
    private String titulo;

    @Column(name = "data_emicao",nullable = false)
    private LocalDateTime dataEmicao;

    @Column(nullable = false)
    private LocalDateTime inicio;

    @Column(nullable = false)
    private LocalDateTime termino;

    @NotBlank
    @Column(length = 250, nullable = false)
    private String pauta;

    @NotBlank
    @Column(length = 250, nullable = false)
    private String descricao;

    // começa a ATA com status de RASCUNHO
    @Column(name = "status_ata", length = 15, nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusAta statusAta = StatusAta.RASCUNHO;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private Visibilidade visibilidade = Visibilidade.PUBLICO;

    @Column(name = "data_inicio", nullable = false)
    private LocalDateTime dataInicio;

    @Column(name = "data_publicacao", nullable = false)
    private LocalDateTime dataPublicacao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "setor_id", nullable = false)
    private Setor setor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "emissor_id", nullable = false)
    private Funcionario emissor;

    @Size(min = 1, max = 5, message = "A Ata deve ter no minimo uma palavra-chave ou no maximo 5 palavras-chaves")
    @ManyToMany
    @JoinTable(name = "ata_palavra_chave",
    joinColumns = @JoinColumn(name = "ata_id"),
    inverseJoinColumns = @JoinColumn(name = "palavra_chave_id"))
    private Set<PalavraChave> palavraChaves = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "ata_participante_externo",
    joinColumns = @JoinColumn(name = "participante_externo_id"),
    inverseJoinColumns = @JoinColumn(name = "ata_id"))
    private Set<ParticipanteExterno> participanteExternos = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "ata_participante_interno",
    joinColumns = @JoinColumn(name = "ata_id"),
    inverseJoinColumns = @JoinColumn(name = "funcionario_id"))
    private Set<Funcionario> funcionarios = new HashSet<>();

    @OneToMany(mappedBy = "sugestao_revisao", fetch = FetchType.EAGER)
    private SugestaoRevisao sugestaoRevisao;
}