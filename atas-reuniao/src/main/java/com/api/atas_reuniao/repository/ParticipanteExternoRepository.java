package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.ParticipanteExterno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

public interface ParticipanteExternoRepository extends JpaRepository<ParticipanteExterno, BigInteger> {

    List<ParticipanteExterno> findByEmpresaOrderByNomeAsc(String empresa);

    Optional<ParticipanteExterno> findByEmailIgnoreCase(String email);
}