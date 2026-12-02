package com.api.atas_reuniao.mapper;

import com.api.atas_reuniao.dto.request.FuncionarioRequest;
import com.api.atas_reuniao.dto.response.FuncionarioResponse;
import com.api.atas_reuniao.entity.Funcionario;
import com.api.atas_reuniao.entity.Setor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioRequest funcionarioRequest, Setor setor){
        return Funcionario.builder()
                .nome(funcionarioRequest.nome())
                .email(funcionarioRequest.email())
                .setor(setor)
                .build();
    }

    public FuncionarioResponse toResponse(Funcionario funcionario){
        return new FuncionarioResponse(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getEmail(),
                funcionario.getSetor().getSigla(),
                funcionario.isAtivo()
        );
    }

    public List<FuncionarioResponse> toResponseList(List<Funcionario> funcionarios){
        return funcionarios.stream().map(this::toResponse).toList();
    }
}
