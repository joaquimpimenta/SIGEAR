package com.api.atas_reuniao.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigInteger;

public record FuncionarioRequest (
        @NotBlank
        @Size(max = 250)
        String nome,

        @NotBlank
        @Size(max = 200)
        String email,

        BigInteger setorId
) {}
