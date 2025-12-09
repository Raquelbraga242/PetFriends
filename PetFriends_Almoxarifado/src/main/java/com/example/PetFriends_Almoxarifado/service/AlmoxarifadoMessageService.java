package com.example.PetFriends_Almoxarifado.service;

import com.example.PetFriends_Almoxarifado.model.*;
import com.example.PetFriends_Almoxarifado.repository.EstoqueRepository;
import com.example.PetFriends_Pedidos.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlmoxarifadoMessageService {

    private static final Logger log = LoggerFactory.getLogger(AlmoxarifadoMessageService.class);

    private final EstoqueRepository estoqueRepository;

    public AlmoxarifadoMessageService(EstoqueRepository estoqueRepository) {
        this.estoqueRepository = estoqueRepository;
    }

    public void processarEvento(PedidoEvento evento) {
        log.info("Almoxarifado recebeu evento pedidoId={}", evento.pedidoId());

        List<ItemPedidoDTO> itens = evento.itens();

        for (ItemPedidoDTO item : itens) {
            String produtoId = item.produtoId();
            int quantidadeRequerida = item.quantidade();

            Estoque estoque = estoqueRepository.findByProdutoId(produtoId)
                    .orElseGet(() -> {
                        LocalizacaoFisica local = new LocalizacaoFisica("A", "1", "P1");
                        Estoque novo = new Estoque(produtoId, 100, local);
                        log.info("Criando estoque simulado para produto={} quantidade=100", produtoId);
                        return estoqueRepository.save(novo);
                    });

            int disponivel = estoque.getQuantidadeDisponivel();
            if (disponivel >= quantidadeRequerida) {
                estoque.setQuantidadeDisponivel(disponivel - quantidadeRequerida);
                estoqueRepository.save(estoque);
                log.info("Reservado produto={} qtd={} restante={}", produtoId, quantidadeRequerida, estoque.getQuantidadeDisponivel());
            } else {
                log.warn("Estoque insuficiente para produto={} requisitado={} disponível={}", produtoId, quantidadeRequerida, disponivel);
            }
        }

        log.info("Processamento em almoxarifado concluído para pedidoId={}", evento.pedidoId());
    }
}
