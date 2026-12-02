package com.api.atas_reuniao.dto.response;

import com.api.atas_reuniao.enums.StatusAta;
import com.api.atas_reuniao.enums.Visibilidade;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.List;

public record AtaReponse(
        Long id,
        String titulo,
        LocalDateTime dataEmissao,
        LocalDateTime inicio,
        LocalDateTime termino,
        String pauta,
        String descricao,
        String setor,
        String emissor,
        StatusAta status,
        Visibilidade visibilidade,
        LocalDateTime fimPrazoRevisao,
        LocalDateTime dataPublicacao,
        List<String> palavrasChave,
        List<String> participantesInternos,
        List<String> participantesExternos,
        long totalSugestoes
) {}
