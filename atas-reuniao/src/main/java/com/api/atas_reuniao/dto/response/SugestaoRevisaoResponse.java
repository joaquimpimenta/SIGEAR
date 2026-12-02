package com.api.atas_reuniao.dto.response;

import java.math.BigInteger;
import java.time.LocalDateTime;

public record SugestaoRevisaoResponse(
        BigInteger id,
        String texto,
        LocalDateTime dataHora
) {}
