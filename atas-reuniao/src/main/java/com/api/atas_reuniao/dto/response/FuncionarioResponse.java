package com.api.atas_reuniao.dto.response;

// no String setor devolve apenas a sigla e nunca a entidade inteira
public record FuncionarioResponse(
        Long id,
        String nome,
        String email,
        String setor,
        boolean ativo
) {}