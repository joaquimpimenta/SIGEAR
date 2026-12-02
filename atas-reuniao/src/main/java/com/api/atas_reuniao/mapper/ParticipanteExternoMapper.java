package com.api.atas_reuniao.mapper;

import com.api.atas_reuniao.dto.request.ParticipanteExternoRequest;
import com.api.atas_reuniao.entity.ParticipanteExterno;
import org.springframework.stereotype.Component;

@Component
public class ParticipanteExternoMapper {

    public ParticipanteExterno toEntity(ParticipanteExternoRequest participanteExternoRequest){
        return ParticipanteExterno.builder()
                .nome(participanteExternoRequest.nome())
                .email(participanteExternoRequest.email())
                .empresa(participanteExternoRequest.empresa())
                .build();
    }
}
