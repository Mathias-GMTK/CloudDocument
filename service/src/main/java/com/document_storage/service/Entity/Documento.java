package com.document_storage.service.Entity;


import com.document_storage.service.DTODocumento.CreateDocumentoRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Documento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Por favor informar um titulo")
    private String titulo;

    @Column(length = 500)
    private String descricao;

    @Column(nullable = false)
    @NotBlank(message = "Por favor adicionar o arquivo") //Adiciona o tipo de arquivo
    private String tipo;

    @Column(nullable = false)
    private Long tamanho;

    @Column(nullable = false)
    private String armazenamento; // Coloca a URL ou caminho S3

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDate criadoEm;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDate atualizadoEm;

    @Column(name = "Deletado_em")
    private LocalDateTime deletadoEm;

    public Documento(CreateDocumentoRequest dados){
        this.titulo = dados.titulo();
        this.descricao = dados.descricao();
        this.tipo = dados.tipo();
        this.tamanho = dados.tamanho();
        this.armazenamento = dados.armazenamento();
        this.criadoEm = dados.criadoEm();
        this.atualizadoEm = dados.atualizadoEm();
        this.deletadoEm = dados.deletadoEm();
    }
}
