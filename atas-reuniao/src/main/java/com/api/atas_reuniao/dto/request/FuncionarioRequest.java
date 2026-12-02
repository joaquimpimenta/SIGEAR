package com.api.atas_reuniao.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigInteger;

public record FuncionarioRequest (
        @NotBlank
        @Size(max = 250)
        String nome,

        @NotBlank
        @Email
        @Size(max = 150)
        String email,

        @NotNull(message = "Setor é obrigatorio")
        Long setorId
) {}
