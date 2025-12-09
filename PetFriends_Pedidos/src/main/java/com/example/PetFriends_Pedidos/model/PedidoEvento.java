package com.example.PetFriends_Pedidos.model;

import java.util.List;

public record PedidoEvento(
        Long pedidoId,
        String clienteId,
        List<ItemPedidoDTO> itens
) {}
