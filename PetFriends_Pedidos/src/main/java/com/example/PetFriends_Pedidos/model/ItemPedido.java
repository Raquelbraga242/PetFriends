package com.example.PetFriends_Pedidos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "item_pedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public void setProdutoId(String produtoId) {
        this.produtoId = produtoId;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    private String produtoId;
    private Integer quantidade;

    protected ItemPedido() {}

    public ItemPedido(String produtoId, Integer quantidade) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
    }

    public Long getId() { return id; }
    public String getProdutoId() { return produtoId; }
    public Integer getQuantidade() { return quantidade; }
}
