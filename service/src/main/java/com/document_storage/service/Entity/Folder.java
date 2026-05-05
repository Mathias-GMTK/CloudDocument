package com.document_storage.service.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "Folder")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Folder {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;


    @Column(nullable = false)
    @NotBlank(message = "Nome da pasta")
    private String name;

    @Column(length = 500)
    private String descricao;

    @Column(name = "parent_id")
    private UUID parentId;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDate criadoEm;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDate atualizdoEm;

    @Column(name = "Deletado_em")
    private LocalDateTime deletadoEm;

}
