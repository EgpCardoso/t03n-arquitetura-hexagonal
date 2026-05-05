package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.listener;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.dto.PedidoDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.mapper.PedidoDTOMapper;

import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

@Component
public class CriarPedidoSqsAdapter {
    private final PedidoServicePort pedidoServicePort;

    public CriarPedidoSqsAdapter(PedidoServicePort pedidoServicePort) {
        this.pedidoServicePort = pedidoServicePort;
    }

    @SqsListener("${queue.order-events}")
    public void listen(PedidoDTO dto) {
        System.out.println("Mensagem recebida: " + dto.getCustomerId());

        PedidoBO pedidoBO = PedidoDTOMapper.toBo(dto);

        pedidoServicePort.criarPedido(pedidoBO);

        System.out.println("Mensagem consumida com sucesso.");
    };

}
