package com.example.PetFriends_Almoxarifado.repository;

import com.example.PetFriends_Almoxarifado.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
    Optional<Estoque> findByProdutoId(String produtoId);
}
