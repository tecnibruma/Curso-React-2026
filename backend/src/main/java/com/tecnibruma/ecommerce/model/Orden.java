package com.tecnibruma.ecommerce.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    // Datos del cliente / obra
    private String nombreCliente;
    private String emailCliente;
    private String telefonoCliente;
    private String direccionObra;
    private String observaciones;

    // Estados: "PRESUPUESTO_SOLICITADO", "PENDIENTE_PAGO", "PAGADO", "CANCELADO"
    private String estado;

    private Double total;

    // Campos preparados para Mercado Pago
    private String mpPreferenceId;
    private String mpPaymentId;

    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleOrden> detalles = new ArrayList<>();
}