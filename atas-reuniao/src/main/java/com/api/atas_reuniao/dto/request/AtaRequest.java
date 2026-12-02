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
        @Size(max = 100)
        String titulo,

        @NotBlank(message = "Inicio é obrigatorio")
        LocalDateTime inicio,

        @NotBlank(message = "Terminno é obrigatorio")
        LocalDateTime termino,

        @NotBlank(message = "Pauta é obrigatória")
        String pauta,

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        @NotNull(message = "Setor é obrigatorio")
        BigInteger setorId,

        Visibilidade visibilidade,

        // o @Size de fora do List valida a quantidade já o de dentro valida a quantidade de caracteres
        @NotNull
        @Size(min = 1, max = 5, message = "Informe de 1 a 5 palavras-chaves")
        List<@NotBlank @Size(max = 50) String> palavrasChaves,

        List<BigInteger> participantesInternosId,

        List<@Valid ParticipanteExternoRequest> participanteExterno
) {}
