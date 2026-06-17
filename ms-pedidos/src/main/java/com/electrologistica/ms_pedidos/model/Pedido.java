package com.electrologistica.ms_pedidos.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long productoId; // Solo guardamos el ID, están en BD separadas
    private Integer cantidadSolicitada;
    private String cliente;
}