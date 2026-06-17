package com.electrologistica.ms_inventario.controller;

import com.electrologistica.ms_inventario.model.Producto;
import com.electrologistica.ms_inventario.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository repository;

    // TRUCO MAESTRO: Esto inserta el producto "1" automáticamente al encender.
    // ¡Se acabaron las bases de datos vacías!
    @PostConstruct
    public void cargarDatosIniciales() {
        if (repository.count() == 0) {
            Producto producto = new Producto();
            producto.setNombre("Monitor Gamer 144Hz");
            producto.setStock(50);
            repository.save(producto);
            System.out.println("✅ Producto insertado automáticamente en la bodega con ID: " + producto.getId());
        }
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    @GetMapping("/{id}")
    public Producto obtenerProducto(@PathVariable("id") Long id) { 
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }
    @GetMapping
    public List<Producto> listarTodos() {
        return repository.findAll();
    }
}