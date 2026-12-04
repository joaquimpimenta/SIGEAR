package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.util.List;

public interface SetorRepository extends JpaRepository<Setor, Long> {

    List<Setor> findByAtivoTrueOrderBySiglaAsc();

    boolean existsBySiglaIgnoreCase(String sigla);

    boolean existsBySiglaIgnoreCaseAndIdNot(String sigla, Long id);
}
