package com.example.PetFriends_Pedidos.controller;

import com.example.PetFriends_Pedidos.model.ItemPedido;
import com.example.PetFriends_Pedidos.model.Pedido;
import com.example.PetFriends_Pedidos.repository.PedidoRepository;
import com.example.PetFriends_Pedidos.service.PedidoEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final PedidoEventPublisher publisher;

    public PedidoController(PedidoRepository pedidoRepository,
                            PedidoEventPublisher publisher) {
        this.pedidoRepository = pedidoRepository;
        this.publisher = publisher;
    }

    @PostMapping
    public Pedido criar(@RequestBody CriarPedidoRequest request) {

        List<ItemPedido> itens = request.itens().stream()
                .map(i -> new ItemPedido(i.produtoId(), i.quantidade()))
                .toList();

        Pedido pedido = new Pedido(request.clienteId(), itens);
        Pedido salvo = pedidoRepository.save(pedido);

        publisher.publicarPedidoCriado(salvo);

        return salvo;
    }
}
