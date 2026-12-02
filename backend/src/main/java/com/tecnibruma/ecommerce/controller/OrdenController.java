package com.tecnibruma.ecommerce.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tecnibruma.ecommerce.dto.CrearOrdenRequestDTO;
import com.tecnibruma.ecommerce.model.Orden;
import com.tecnibruma.ecommerce.service.OrdenService;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*")
public class OrdenController {

    private final OrdenService ordenService;

    public OrdenController(OrdenService ordenService) {
        this.ordenService = ordenService;
    }

    @GetMapping
    public List<Orden> listar() {
        return ordenService.listarOrdenes();
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> crearOrden(@RequestBody CrearOrdenRequestDTO request) {
        try {
            Orden nuevaOrden = ordenService.crearOrden(request);
            return ResponseEntity.ok(nuevaOrden);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}