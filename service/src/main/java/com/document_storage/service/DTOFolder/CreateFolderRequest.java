package com.document_storage.service.DTOFolder;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record CreateFolderRequest(

        @NotBlank
        String name,

        @NotBlank
        String descricao,

        @NotBlank
        UUID parentId,

        @NotBlank
        LocalDate criadoEm,

        @NotBlank
        LocalDate atualizadoEm,

        @NotBlank
        LocalDateTime DeletadoEm
) {
}
