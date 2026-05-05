package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.dto.OrderItem;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.dto.PedidoDTO;

import java.util.List;
import java.util.stream.Collectors;

public class PedidoDTOMapper {

    public static PedidoBO toBo(PedidoDTO dto) {
        PedidoBO pedidoBO = new PedidoBO();

        pedidoBO.setCep(dto.getZipCode());

        PessoaBO pessoa = new PessoaBO();
        pessoa.setId(dto.getCustomerId());
        pedidoBO.setPessoa(pessoa);

        List<PedidoProdutoBO> items = dto.getOrderItems().stream()
            .map(PedidoDTOMapper::mapOrderItemToPedidoProdutoBO)
            .collect(Collectors.toList());
        pedidoBO.setItens(items);

        return pedidoBO;
    }

    private static PedidoProdutoBO mapOrderItemToPedidoProdutoBO(OrderItem orderItem) {
        PedidoProdutoBO pedidoProdutoBO = new PedidoProdutoBO();

        pedidoProdutoBO.setQuantidade(orderItem.getAmount());

        ProdutoBO produto = new ProdutoBO();
        produto.setId(orderItem.getSku());
        pedidoProdutoBO.setProduto(produto);

        return pedidoProdutoBO;
    }
}
