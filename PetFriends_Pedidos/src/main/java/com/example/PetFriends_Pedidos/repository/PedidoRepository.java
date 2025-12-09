package com.example.PetFriends_Pedidos.repository;

import com.example.PetFriends_Pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
