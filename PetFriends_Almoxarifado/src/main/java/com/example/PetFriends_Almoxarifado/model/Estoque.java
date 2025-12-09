package com.example.PetFriends_Almoxarifado.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "estoque")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String produtoId;

    @Column(nullable = false)
    private Integer quantidadeDisponivel;

    @Embedded
    private LocalizacaoFisica localizacaoFisica;

    private Instant dataUltimaAtualizacao;

    protected Estoque() {}

    public Estoque(String produtoId, Integer quantidadeDisponivel, LocalizacaoFisica localizacaoFisica) {
        this.produtoId = produtoId;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.localizacaoFisica = localizacaoFisica;
        this.dataUltimaAtualizacao = Instant.now();
    }

    public Long getId() { return id; }
    public String getProdutoId() { return produtoId; }
    public Integer getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public LocalizacaoFisica getLocalizacaoFisica() { return localizacaoFisica; }
    public Instant getDataUltimaAtualizacao() { return dataUltimaAtualizacao; }

    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.dataUltimaAtualizacao = Instant.now();
    }
}
