package com.tecnibruma.ecommerce.dto;

import java.util.List;

import lombok.Data;

@Data
public class CrearOrdenRequestDTO {
    private String nombreCliente;
    private String emailCliente;
    private String telefonoCliente;
    private String direccionObra;
    private String observaciones;
    private boolean pagarConMercadoPago;
    private List<ItemOrdenDTO> items;
}