package com.document_storage.service.DTODocumento;

import com.document_storage.service.Entity.Documento;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record DocumentoResponse(Long id, String titulo, String descricao, String tipo, Long tamanho, String armazenameto, LocalDate criadoEm, LocalDate atualizadoEm, LocalDateTime deletadoEm){
    public DocumentoResponse(Documento documento){this(documento.getId(), documento.getTitulo(), documento.getDescricao(), documento.getTipo(), documento.getTamanho(), documento.getArmazenamento(), documento.getCriadoEm(), documento.getAtualizadoEm(), documento.getDeletadoEm());}

}
