package com.electrologistica.bff.controller;

import com.electrologistica.bff.clients.MsInventarioClient;
import com.electrologistica.bff.clients.MsPedidosClient;
import com.electrologistica.bff.dto.DashboardResponse;
import com.electrologistica.bff.dto.PedidoDTO;
import com.electrologistica.bff.dto.ProductoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bff")
@CrossOrigin(origins = "*")
public class BffController {

    @Autowired
    private MsPedidosClient pedidosClient;

    @Autowired
    private MsInventarioClient inventarioClient;

    @GetMapping("/dashboard/pedido/{id}")
    public DashboardResponse obtenerDashboard(@PathVariable("id") Long id) {
        
        // 1. Buscamos el pedido en el puerto 8082
        PedidoDTO pedido = pedidosClient.obtenerPedido(id);
        
        // 2. Con el productoId del pedido, buscamos el nombre en el puerto 8081
        ProductoDTO producto = inventarioClient.obtenerProducto(pedido.getProductoId());
        
        // 3. Armamos la caja consolidada
        DashboardResponse respuesta = new DashboardResponse();
        respuesta.setPedidoId(pedido.getId());
        respuesta.setCliente(pedido.getCliente());
        respuesta.setNombreProducto(producto.getNombre());
        respuesta.setCantidad(pedido.getCantidadSolicitada());
        
        return respuesta;
    }
}