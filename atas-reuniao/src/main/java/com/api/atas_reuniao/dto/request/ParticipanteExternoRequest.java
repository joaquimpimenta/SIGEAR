package com.api.atas_reuniao.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ParticipanteExternoRequest(

        @NotBlank(message = "nome é obrigatorio")
        String nome,

        @NotBlank(message = "email é obrigatorio")
        @Email
        String email,

        // empresa é opcional
        String empresa
) {}