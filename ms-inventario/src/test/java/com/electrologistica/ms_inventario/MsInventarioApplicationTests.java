package com.electrologistica.ms_inventario;

import com.electrologistica.ms_inventario.controller.ProductoController;
import com.electrologistica.ms_inventario.model.Producto;
import com.electrologistica.ms_inventario.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class MsInventarioApplicationTests {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoController controller;

    @BeforeEach
    void setUp() {
        // Inicializamos los Mocks manualmente para no depender de librerías externas
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testObtenerProducto() {
        // A) Preparamos un producto de mentira (Mock)
        Producto productoMock = new Producto();
        productoMock.setId(1L);
        productoMock.setNombre("Monitor Gamer 144Hz");
        productoMock.setStock(50);

        // B) Le decimos al repositorio falso qué debe responder cuando busquen el ID 1
        when(repository.findById(1L)).thenReturn(Optional.of(productoMock));

        // C) Ejecutamos el método de tu controlador real
        Producto resultado = controller.obtenerProducto(1L);

        // D) Comprobamos que el resultado sea correcto (Asserts)
        assertNotNull(resultado);
        assertEquals("Monitor Gamer 144Hz", resultado.getNombre());
        assertEquals(50, resultado.getStock());
        
        System.out.println("✅ PRUEBA UNITARIA EXITOSA: El controlador funciona perfecto.");
    }
}