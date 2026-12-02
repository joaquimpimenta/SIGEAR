package com.api.atas_reuniao.dto.response;

public record SetorResponse(

        Long id,
        String sigla,
        String nome,
        boolean ativo
) {}
