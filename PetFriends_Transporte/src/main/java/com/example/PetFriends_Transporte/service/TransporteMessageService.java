package com.example.PetFriends_Transporte.service;

import com.example.PetFriends_Transporte.model.*;
import com.example.PetFriends_Pedidos.model.PedidoEvento;
import com.example.PetFriends_Pedidos.model.ItemPedido;
import com.example.PetFriends_Transporte.repository.EntregaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TransporteMessageService {

    private static final Logger log = LoggerFactory.getLogger(TransporteMessageService.class);

    private final EntregaRepository entregaRepository;

    public TransporteMessageService(EntregaRepository entregaRepository) {
        this.entregaRepository = entregaRepository;
    }

    public void processarEvento(PedidoEvento evento) {

        log.info("Transporte recebeu evento pedidoId={}", evento.pedidoId());

        Long pedidoId = evento.pedidoId();
        String clienteId = evento.clienteId();

        EnderecoEntrega endereco = new EnderecoEntrega(
                "Rua Exemplo",
                "123",
                "Cidade",
                "Estado",
                "00000-000"
        );

        if (entregaRepository.existsById(pedidoId)) {
            log.info("Entrega já existe para pedidoId={}", pedidoId);
            return;
        }

        Entrega nova = new Entrega(pedidoId, clienteId, endereco);
        entregaRepository.save(nova);

        log.info("Entrega criada para pedidoId={}", pedidoId);
    }
}
