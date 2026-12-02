package com.api.atas_reuniao.dto.request;

import jakarta.validation.constraints.NotBlank;

public record SetorRequest(

        @NotBlank(message = "Sigla é obrigatória ")
        String sigla,
        @NotBlank(message = "Nome é obrigatório")
        String nome
) {
}
