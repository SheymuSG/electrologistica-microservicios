package com.electrologistica.ms_inventario.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // Lombok genera getters y setters automáticamente
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer stock;
}