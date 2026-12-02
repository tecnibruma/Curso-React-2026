package com.tecnibruma.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tecnibruma.ecommerce.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Al extender de JpaRepository ya tenemos métodos listos como save, findAll, findById y delete.
}