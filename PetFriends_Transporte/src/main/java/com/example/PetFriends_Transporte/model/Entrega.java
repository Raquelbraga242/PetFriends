package com.example.PetFriends_Transporte.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "entrega")
public class Entrega {

    @Id
    private Long pedidoId;

    private String clienteId;

    @Enumerated(EnumType.STRING)
    private StatusEntrega status;

    @Embedded
    private EnderecoEntrega enderecoEntrega;

    private Instant dataCriacao;
    private Instant dataAtualizacao;

    protected Entrega() {}

    public Entrega(Long pedidoId, String clienteId, EnderecoEntrega enderecoEntrega) {
        this.pedidoId = pedidoId;
        this.clienteId = clienteId;
        this.enderecoEntrega = enderecoEntrega;
        this.status = StatusEntrega.PENDENTE;
        this.dataCriacao = Instant.now();
        this.dataAtualizacao = Instant.now();
    }

    public Long getPedidoId() { return pedidoId; }
    public String getClienteId() { return clienteId; }
    public StatusEntrega getStatus() { return status; }
    public EnderecoEntrega getEnderecoEntrega() { return enderecoEntrega; }
    public Instant getDataCriacao() { return dataCriacao; }
    public Instant getDataAtualizacao() { return dataAtualizacao; }

    public void setStatus(StatusEntrega status) {
        this.status = status;
        this.dataAtualizacao = Instant.now();
    }
}
