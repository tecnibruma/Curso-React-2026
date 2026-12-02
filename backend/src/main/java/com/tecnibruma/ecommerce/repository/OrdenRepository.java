package com.tecnibruma.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecnibruma.ecommerce.model.Orden;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
}
