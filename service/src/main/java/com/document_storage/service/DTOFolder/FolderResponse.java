package com.document_storage.service.DTOFolder;

import com.document_storage.service.Entity.Folder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record FolderResponse(Long id, String name, String descricao, UUID parentId, LocalDate criadoEm, LocalDate atualizadoEm, LocalDateTime deletadoEm) {
    public FolderResponse (Folder folder){this(folder.getId(), folder.getName(), folder.getDescricao(), folder.getParentId(), folder.getCriadoEm(), folder.getAtualizdoEm(), folder.getDeletadoEm());}
}
