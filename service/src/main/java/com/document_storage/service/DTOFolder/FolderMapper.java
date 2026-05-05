package com.document_storage.service.DTOFolder;


import com.document_storage.service.Entity.Folder;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FolderMapper {

    FolderResponse toResponse (Folder folder);

    Folder toEntity (CreateFolderRequest request);

}
