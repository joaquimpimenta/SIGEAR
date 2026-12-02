package com.api.atas_reuniao.dto.response;

import com.api.atas_reuniao.entity.Setor;

import java.math.BigInteger;

public record FuncionarioResponse(
        BigInteger id,
        String nome,
        String email,
        Setor setor,
        boolean ativo
) {}