package com.example.PetFriends_Pedidos.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clienteId;

    private Instant dataCriacao;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "pedido_id")
    private List<ItemPedido> itens = new ArrayList<>();

    protected Pedido() {}

    public Pedido(String clienteId, List<ItemPedido> itens) {
        this.clienteId = clienteId;
        this.dataCriacao = Instant.now();
        this.itens.addAll(itens);
    }

    public Long getId() { return id; }
    public String getClienteId() { return clienteId; }
    public Instant getDataCriacao() { return dataCriacao; }
    public List<ItemPedido> getItens() { return itens; }
}
