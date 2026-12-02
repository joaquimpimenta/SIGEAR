package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.Setor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface SetorRepository extends JpaRepository<Setor, BigInteger> {
}
