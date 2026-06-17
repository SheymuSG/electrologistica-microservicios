package com.electrologistica.ms_pedidos.controller;

import com.electrologistica.ms_pedidos.client.InventarioClient;
import com.electrologistica.ms_pedidos.client.ProductoDTO;
import com.electrologistica.ms_pedidos.model.Pedido;
import com.electrologistica.ms_pedidos.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private InventarioClient inventarioClient;

    // Método para CREAR un pedido (El que usas desde Postman)
    @PostMapping
    public String crearPedido(@RequestBody Pedido pedido) {
        ProductoDTO producto = inventarioClient.obtenerProducto(pedido.getProductoId());

        if (producto.getStock() >= pedido.getCantidadSolicitada()) {
            repository.save(pedido);
            return "Pedido creado con éxito para el producto: " + producto.getNombre();
        } else {
            return "Error: Stock insuficiente. Stock actual: " + producto.getStock();
        }
    }

    // Método para BUSCAR un pedido (El que el BFF y React necesitan)
@GetMapping("/{id}")
    public Pedido obtenerPedido(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }
}    
