package com.api.atas_reuniao.repository;

import com.api.atas_reuniao.entity.Funcionario;
import com.api.atas_reuniao.entity.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, BigInteger> {

    List<Funcionario> findByAtivoTrueOrderByNomeAsc();

    List<Funcionario> findBySetorAndAtivoTrueOrderByNomeAsc(Setor setor);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, BigInteger id);

    boolean existsBySetorAndAtivoTrue(Setor setor);

}
