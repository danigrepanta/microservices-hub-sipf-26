package com.github.danigrepanta.ms.pedidos.repositories;

import com.github.danigrepanta.ms.pedidos.entities.ItemDoPedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemDoPedidoRepository extends JpaRepository<ItemDoPedido, Long> {
}
