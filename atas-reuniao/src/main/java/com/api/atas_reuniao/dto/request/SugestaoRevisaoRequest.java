package com.api.atas_reuniao.dto.request;

import jakarta.validation.constraints.NotBlank;

public record SugestaoRevisaoRequest(
        @NotBlank
        String texto
) {}
