package com.github.danigrepanta.ms.pedidos.service;


import com.github.danigrepanta.ms.pedidos.dto.ItemDoPedidoDTO;
import com.github.danigrepanta.ms.pedidos.dto.PedidoDTO;
import com.github.danigrepanta.ms.pedidos.entities.ItemDoPedido;
import com.github.danigrepanta.ms.pedidos.entities.Pedido;
import com.github.danigrepanta.ms.pedidos.entities.Status;
import com.github.danigrepanta.ms.pedidos.repositories.ItemDoPedidoRepository;
import com.github.danigrepanta.ms.pedidos.repositories.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.time.LocalDate;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;


    @Autowired
    private ItemDoPedidoRepository itemDoPedidoRepository;


    @Transactional (readOnly = true)
    public List<PedidoDTO> findAllPedidos () {
        return pedidoRepository.findAll()
                .stream().map(PedidoDTO::new).toList();
    }

    @Transactional (readOnly = true)
    public PedidoDTO findPedidoById (Long id) {

        Pedido pedido = pedidoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado. ID: " + id)
        );

        return new PedidoDTO(pedido);
    }
}

@Transactional
 public PedidoDTO savePedido (PedidoDTO pedidoDTO) {

    Pedido pedido = new Pedido();
    pedido.setData(LocalDate.now());
    pedido.setStatus(Status.CRIADO);
    mapDtoTOPedido (pedidoDTO, pedido);
    pedido.calcularValorTotalDoPedido();
    pedido = pedidoRepository.save (pedido);
    return new PedidoDTO(pedido);
}

private void mapDtoToPedido(PedidoDTO pedidoDTO, Pedido pedido) {

    pedido.setNome(pedidoDTO.getNome());
    pedido.setCpf(pedidoDTO.getCpf());

    for (ItemDoPedidoDTO itemDTO : pedidoDT0.getItens()) {
        ItemDoPedido itemPedido = new ItemDoPedido();
        itemPedido.setQuantidade(itemDTO.getQuantidade());
        itemPedido.setDescricao(itemDTO.getDescricao());
        itemPedido.setPrecoUnitario(itemDTO.getPrecoUnitario());
        itemPedido.setPedido(pedido);
        pedido.getItens().add(itemPedido);

    }

    @Transactional
    public PedidoDTO updatePedido (Long id, PedidoDTO pedidoDTO) {
    try {
        Pedido pedido = pedidoRepository.getReferenceById(id);
        pedido.getItens().clear();
        pedido.setData(LocalDate.now());
        pedido.setStatus(Status.CRIADO);
        mapDtoToPedido(pedidoDTO, pedido);
        pedido.calcularValorTotalDoPedido();
        pedido = pedidoRepository.save(pedido);
        return new PedidoDTO(pedido);
    } catch (EntityNotFoundException e) {
        throw new ResourceNotFoundException("Recurso não encontrado. ID: " + id);

}

        @Transactional
        public void deletePedidoById(Long id) {

        if(!pedidoRepository.existsById(id)){
            throw new ResourceNotFoundException("Recurso não encontrado. ID: " + id);
            pedidoRepository.deleteById(id);
}

