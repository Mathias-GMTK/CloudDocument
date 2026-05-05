package com.document_storage.service.DTODocumento;


import com.document_storage.service.Entity.Documento;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentoMapper {

    // Converte Entity para DTO (resposta)
    DocumentoResponse toResponse(Documento documento);
    // Converte DTO para Entity (requisição)
    Documento toEntity(CreateDocumentoRequest request);

}
