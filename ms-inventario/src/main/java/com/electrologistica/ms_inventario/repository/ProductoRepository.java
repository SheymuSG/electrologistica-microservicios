package com.electrologistica.ms_inventario.repository;

import com.electrologistica.ms_inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}