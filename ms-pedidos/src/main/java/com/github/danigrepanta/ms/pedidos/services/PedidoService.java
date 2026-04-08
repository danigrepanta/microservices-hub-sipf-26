package com.github.danigrepanta.ms.pedidos.services;

import com.github.danigrepanta.ms.pedidos.dto.PedidoDTO;
import com.github.danigrepanta.ms.pedidos.entities.Pedido;
import com.github.danigrepanta.ms.pedidos.exceptions.ResourceNotFoundException;
import com.github.danigrepanta.ms.pedidos.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {


    @Autowired
    private PedidoRepository pedidoRepository;

    @Transactional (readOnly = true)
    public List<PedidoDTO> findAllPedidos (Long id) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado. ID:" + id)
        );

        return new PedidoDTO(pedido);
    }
}
