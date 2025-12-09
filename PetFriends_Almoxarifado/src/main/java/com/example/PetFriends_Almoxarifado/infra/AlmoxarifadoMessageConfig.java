package com.example.PetFriends_Almoxarifado.infra;

import com.example.PetFriends_Almoxarifado.service.AlmoxarifadoMessageService;
import com.example.PetFriends_Pedidos.model.PedidoEvento;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class AlmoxarifadoMessageConfig {

    @Bean
    public Consumer<PedidoEvento> pedidosInAlmoxarifado(AlmoxarifadoMessageService service) {
        return service::processarEvento;
    }
}
