package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.Ata;
import com.api.atas_reuniao.entity.Setor;
import com.api.atas_reuniao.enums.StatusAta;
import com.api.atas_reuniao.enums.Visibilidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

// falta fazer as query intermediaria e avançadas
public interface AtaRepository extends JpaRepository<Ata, Long> {

    //Atas de um Setor com um Status, da emissão mais recente para a mais antiga.
    List<Ata> findBySetorAndStatusOrderByDataEmissaoDesc(Setor setor, StatusAta statusAta);

    /** Atas que têm a palavra-chave
     * palavrasChave = a lista na Ata;
     * Texto = o atributo da PalavraChave.
     */
    List<Ata> findDistinctByPalavraChavesTextoIgnoreCase(String texto);

    /** Atas cujo título contém o trecho, de uma Visibilidade específica. */
    List<Ata> findByTituloContainingIgnoreCaseAndVisibilidade(String titulo, Visibilidade visibilidade);

    /** Usado pelo agendador: revisões cujo prazo de 2 dias acabou. */
    List<Ata> findByStatusAndDataInicioRevisaoBefore(StatusAta statusAta, LocalDateTime limite);
}
