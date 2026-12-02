package com.api.atas_reuniao.mapper;

import com.api.atas_reuniao.dto.request.SugestaoRevisaoRequest;
import com.api.atas_reuniao.dto.response.SugestaoRevisaoResponse;
import com.api.atas_reuniao.entity.SugestaoRevisao;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SugestaoRevisaoMapper {

    public SugestaoRevisaoResponse toResponse(SugestaoRevisao sugestaoRevisao){
        return new SugestaoRevisaoResponse(
                sugestaoRevisao.getId(),
                sugestaoRevisao.getRevisor().getNome(),
                sugestaoRevisao.getTexto(),
                sugestaoRevisao.getDataHora()
        );
    }

    public List<SugestaoRevisaoResponse> toResponseList(List<SugestaoRevisao> sugestaoRevisaos){
        return sugestaoRevisaos.stream().map(this::toResponse).toList();
    }
}
