package com.document_storage.service.DTODocumento;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreateDocumentoRequest(
        @NotBlank
        String titulo,

        @NotBlank
        String descricao,

        @NotBlank
        String tipo,

        @NotBlank
        Long tamanho,

        @NotBlank
        String armazenamento,

        @NotBlank
        LocalDate criadoEm,

        @NotBlank
        LocalDate atualizadoEm,

        @NotBlank
        LocalDateTime deletadoEm
){

}
