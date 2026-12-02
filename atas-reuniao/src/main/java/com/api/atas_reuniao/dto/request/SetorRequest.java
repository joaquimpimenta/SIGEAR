package com.api.atas_reuniao.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SetorRequest(

        @NotBlank(message = "Sigla é obrigatória ")
        @Size(max = 10)
        String sigla,

        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 100)
        String nome
) {
}
