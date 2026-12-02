package com.api.atas_reuniao.dto.response;

import java.time.LocalDateTime;

public record SugestaoRevisaoResponse(
        Long id,
        String revisor,
        String texto,
        LocalDateTime dataHora
) {}
