package com.electrologistica.ms_pedidos;

import com.electrologistica.ms_pedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MsPedidosApplicationTests {

    @Test
    void testEntidadPedido() {
        // 1. Creamos un pedido real
        Pedido pedido = new Pedido();
        
        // 2. Le asignamos los datos de prueba
        pedido.setId(1L);
        pedido.setCliente("Empresa Distribuidora Sur");
        pedido.setProductoId(100L);
        pedido.setCantidadSolicitada(5);

        // 3. Verificamos que la lógica interna funciona
        assertEquals(1L, pedido.getId());
        assertEquals("Empresa Distribuidora Sur", pedido.getCliente());
        assertEquals(100L, pedido.getProductoId());
        assertEquals(5, pedido.getCantidadSolicitada());
    }
}