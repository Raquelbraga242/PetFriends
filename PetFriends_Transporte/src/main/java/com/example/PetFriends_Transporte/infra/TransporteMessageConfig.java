package com.example.PetFriends_Transporte.infra;

import com.example.PetFriends_Pedidos.model.PedidoEvento;
import com.example.PetFriends_Transporte.service.TransporteMessageService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class TransporteMessageConfig {

    @Bean
    public Consumer<PedidoEvento> pedidosInTransporte(TransporteMessageService service) {
        return service::processarEvento;
    }
}
