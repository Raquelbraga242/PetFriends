package com.example.PetFriends_Pedidos.service;

import com.example.PetFriends_Pedidos.model.*;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.cloud.stream.function.StreamBridge;

import java.util.List;

@Service
public class PedidoEventPublisher {

    private final StreamBridge streamBridge;

    public PedidoEventPublisher(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public void publicarPedidoCriado(Pedido pedido) {
        List<ItemPedidoDTO> itensDTO = pedido.getItens().stream()
                .map(i -> new ItemPedidoDTO(i.getProdutoId(), i.getQuantidade()))
                .toList();

        PedidoEvento evento = new PedidoEvento(
                pedido.getId(),
                pedido.getClienteId(),
                itensDTO
        );

        streamBridge.send("pedido-out", MessageBuilder.withPayload(evento).build());
    }
}
