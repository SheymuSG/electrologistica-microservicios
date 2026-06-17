package com.electrologistica.bff.clients;

import com.electrologistica.bff.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Apunta al puerto 8081 (Inventario)
@FeignClient(name = "ms-inventario", url = "http://localhost:8081/api/productos")
public interface MsInventarioClient {
    @GetMapping("/{id}")
    ProductoDTO obtenerProducto(@PathVariable("id") Long id);
}