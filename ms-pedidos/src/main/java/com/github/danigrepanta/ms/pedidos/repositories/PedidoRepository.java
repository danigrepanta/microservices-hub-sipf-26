package com.github.danigrepanta.ms.pedidos.repositories;

import com.github.danigrepanta.ms.pedidos.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
