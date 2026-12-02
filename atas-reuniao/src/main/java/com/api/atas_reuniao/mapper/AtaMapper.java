package com.api.atas_reuniao.mapper;

import com.api.atas_reuniao.dto.response.AtaReponse;
import com.api.atas_reuniao.entity.Ata;
import com.api.atas_reuniao.entity.Funcionario;
import com.api.atas_reuniao.entity.PalavraChave;
import org.springframework.stereotype.Component;

@Component
public class AtaMapper {

    public AtaReponse toResponse(Ata ata, long totalSugestao){
        return new AtaReponse(
                ata.getId(),
                ata.getTitulo(),
                ata.getDataEmicao(),
                ata.getInicio(),
                ata.getTermino(),
                ata.getPauta(),
                ata.getDescricao(),
                ata.getSetor().getSigla(),
                ata.getEmissor().getNome(),
                ata.getStatusAta(),
                ata.getVisibilidade(),
                ata.fimPrazoRevisao(),
                ata.getDataPublicacao(),

                ata.getPalavraChaves().stream().map(PalavraChave::getTexto).sorted().toList(),

                ata.getParticipantesInternos().stream().map(Funcionario::getNome).sorted().toList(),

                ata.getParticipanteExternos().stream().map(p -> p.getNome() + (p.getEmpresa() != null ? "(" + p.getEmpresa() + ")" : "")).sorted().toList(), totalSugestao);
    }



}
