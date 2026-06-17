package com.electrologistica.bff.clients;

import com.electrologistica.bff.dto.PedidoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Apunta al puerto 8082 (Pedidos)
@FeignClient(name = "ms-pedidos", url = "http://localhost:8082/api/pedidos")
public interface MsPedidosClient {
    // Necesitamos asegurarnos de que el MS Pedidos tenga un endpoint GET para buscar un pedido por ID
    @GetMapping("/{id}")
    PedidoDTO obtenerPedido(@PathVariable("id") Long id);
}