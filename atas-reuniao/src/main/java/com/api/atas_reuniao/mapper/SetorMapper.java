package com.api.atas_reuniao.mapper;

import com.api.atas_reuniao.dto.request.SetorRequest;
import com.api.atas_reuniao.dto.response.SetorResponse;
import com.api.atas_reuniao.entity.Setor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SetorMapper {

    public Setor toEntity(SetorRequest setorRequest){
        return Setor.builder()
                .sigla(setorRequest.sigla())
                .nome(setorRequest.nome())
                .build();
    }

    public SetorResponse toResponse(Setor setor){
        return new SetorResponse(
                setor.getId(),
                setor.getSigla(),
                setor.getNome(),
                setor.isAtivo()
        );
    }

    public List<SetorResponse> toResponseList(List<Setor> setores){
        return setores.stream().map(this::toResponse).toList();
    }
}
