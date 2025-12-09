package com.example.PetFriends_Pedidos.controller;

import java.util.List;

public record CriarPedidoRequest(
        String clienteId,
        List<ItemPedidoReq> itens
) {}

record ItemPedidoReq(
        String produtoId,
        Integer quantidade
) {}
