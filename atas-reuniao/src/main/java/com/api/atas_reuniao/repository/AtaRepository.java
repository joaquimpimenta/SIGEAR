package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.Ata;
import com.api.atas_reuniao.entity.Setor;
import com.api.atas_reuniao.enums.StatusAta;
import com.api.atas_reuniao.enums.Visibilidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

// falta fazer as query intermediaria e avançadas
public interface AtaRepository extends JpaRepository<Ata, Long> {

    List<Ata> findBySetorAndStatusOrderByDataEmissaoDesc(Setor setor, StatusAta statusAta);

    List<Ata> findDistinctByPalavraChavesTextoIgnoreCase(String texto);

    List<Ata> findByTituloContainingIgnoreCaseAndVisibilidade(String titulo, Visibilidade visibilidade);

    List<Ata> findByStatusAndDataInicioRevisaoBefore(StatusAta statusAta, LocalDateTime limite);

}