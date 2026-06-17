package com.electrologistica.bff.dto;
import lombok.Data;

@Data
public class PedidoDTO {
    private Long id;
    private Long productoId;
    private Integer cantidadSolicitada;
    private String cliente;
}