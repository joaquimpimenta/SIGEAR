package com.api.atas_reuniao.dto.request;

import com.api.atas_reuniao.enums.Visibilidade;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.List;

public record AtaRequest(

        @NotBlank(message = "Titulo é obrigatório")
        String titulo,

        @NotBlank
        LocalDateTime inicio,

        @NotBlank
        LocalDateTime termino,

        @NotBlank(message = "Pauta é obrigatória")
        String pauta,

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        @NotNull
        BigInteger setorId,

        Visibilidade visibilidade,

        List<@NotBlank @Size(max = 5) String> palavrasChaves,

        List<BigInteger> participantesInternos,

        List<@Valid ParticipanteExternoRequest> participanteExternoRequests
) {}
