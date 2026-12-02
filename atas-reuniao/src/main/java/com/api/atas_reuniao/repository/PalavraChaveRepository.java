package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.PalavraChave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.Optional;

public interface PalavraChaveRepository extends JpaRepository<PalavraChave, BigInteger> {
    Optional<PalavraChave> findByTextoIgnoreCase(String texto);
}
