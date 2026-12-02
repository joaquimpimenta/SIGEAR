package com.api.atas_reuniao.dto.response;

import java.math.BigInteger;

public record SetorResponse(

        BigInteger id,
        String sigla,
        String nome,
        boolean ativo
) {}
