package com.api.atas_reuniao.entity;

import com.api.atas_reuniao.enums.StatusAta;
import com.api.atas_reuniao.enums.Visibilidade;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ata")
public class Ata {

    // 2 dias
    public static final long PRAZO_REVISAO_HORAS = 48;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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
    @Column(columnDefinition = "TEXT", nullable = false)
    private String pauta;

    @NotBlank
    @Column(columnDefinition = "TEXT", nullable = false)
    private String descricao;

    // começa a ATA com status de RASCUNHO
    @Builder.Default
    @Column(name = "status_ata", length = 15, nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusAta statusAta = StatusAta.RASCUNHO;

    @Builder.Default
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private Visibilidade visibilidade = Visibilidade.PUBLICO;

    @Column(name = "data_inicio_revisao")
    private LocalDateTime dataInicioRevisao;

    @Column(name = "data_publicacao")
    private LocalDateTime dataPublicacao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "setor_id", nullable = false)
    private Setor setor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "emissor_id", nullable = false)
    private Funcionario emissor;

    @Builder.Default
    @Size(min = 1, max = 5, message = "A Ata deve ter no minimo uma palavra-chave ou no maximo 5 palavras-chaves")
    @ManyToMany
    @JoinTable(name = "ata_palavra_chave",
    joinColumns = @JoinColumn(name = "ata_id"),
    inverseJoinColumns = @JoinColumn(name = "palavra_chave_id"))
    private Set<PalavraChave> palavraChaves = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "ata_participante_interno",
            joinColumns = @JoinColumn(name = "ata_id"),
            inverseJoinColumns = @JoinColumn(name = "funcionario_id"))
    private Set<Funcionario> participantesInternos = new HashSet<>();

    @Builder.Default
    @ManyToMany
    @JoinTable(name = "ata_participante_externo",
    joinColumns = @JoinColumn(name = "ata_id"),
    inverseJoinColumns = @JoinColumn(name = "participante_externo_id"))
    private Set<ParticipanteExterno> participanteExternos = new HashSet<>();

    @Builder.Default
    @OneToMany(mappedBy = "ata", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SugestaoRevisao> sugestao = new ArrayList<>();

    // regras da ata

    public int totalParticipantes() {
        return participantesInternos.size() + participanteExternos.size();
    }

    public boolean isEmissor(Long funcionarioId){
        return emissor.getId().equals(funcionarioId);
    }

    // verifica sem tem e retorna um valor boolean, e pega o primeiro valor encontrado
    public boolean isParticipanteInterno(Long funcionarioId){
        return participantesInternos.stream().anyMatch(f -> f.getId().equals(funcionarioId));
    }

    // Calcula o prazo limite somando as horas configuradas, retornando null se a revisão não foi iniciada.
    public LocalDateTime fimPrazoRevisao(){
        return dataInicioRevisao == null ? null : dataInicioRevisao.plusHours(PRAZO_REVISAO_HORAS);
    }

    public boolean prazoRevisaoEncerrado(LocalDateTime agora){
        return dataInicioRevisao != null && agora.isAfter(fimPrazoRevisao());
    }

    // Define a permissão de visualização: o emissor sempre vê; nos demais casos, depende do status e da visibilidade.
    public boolean podeSerVistaPor(Long funcionarioId){
        if (isEmissor(funcionarioId)) return true;
        return switch (statusAta) {
            case RASCUNHO -> false;
            case EM_REVISAO, EM_CONCLUSAO -> isParticipanteInterno(funcionarioId);
            case EMITIDA -> visibilidade == Visibilidade.PUBLICO || isParticipanteInterno(funcionarioId);
        };
    }
}