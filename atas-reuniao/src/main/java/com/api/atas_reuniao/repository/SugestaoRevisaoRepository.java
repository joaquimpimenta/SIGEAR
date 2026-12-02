package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.Ata;
import com.api.atas_reuniao.entity.SugestaoRevisao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.List;

public interface SugestaoRevisaoRepository extends JpaRepository<SugestaoRevisao, BigInteger> {

    long countByAta(Ata ata);

    List<SugestaoRevisao> findByAtaOrderByDataHoraAsc(Ata ata);
}