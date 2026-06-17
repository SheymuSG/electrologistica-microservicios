package com.electrologistica.bff.dto;
import lombok.Data;

@Data
public class DashboardResponse {
    private Long pedidoId;
    private String cliente;
    private String nombreProducto; 
    private Integer cantidad;
}