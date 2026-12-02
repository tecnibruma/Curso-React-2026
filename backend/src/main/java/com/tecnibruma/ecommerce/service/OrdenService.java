package com.tecnibruma.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tecnibruma.ecommerce.dto.CrearOrdenRequestDTO;
import com.tecnibruma.ecommerce.dto.ItemOrdenDTO;
import com.tecnibruma.ecommerce.model.DetalleOrden;
import com.tecnibruma.ecommerce.model.Orden;
import com.tecnibruma.ecommerce.model.Producto;
import com.tecnibruma.ecommerce.repository.OrdenRepository;
import com.tecnibruma.ecommerce.repository.ProductoRepository;

@Service
public class OrdenService {

    private final OrdenRepository ordenRepository;
    private final ProductoRepository productoRepository;

    public OrdenService(OrdenRepository ordenRepository, ProductoRepository productoRepository) {
        this.ordenRepository = ordenRepository;
        this.productoRepository = productoRepository;
    }

    public List<Orden> listarOrdenes() {
        return ordenRepository.findAll();
    }

    @Transactional
    public Orden crearOrden(CrearOrdenRequestDTO request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("El carrito o solicitud no puede estar vacío.");
        }

        Orden orden = new Orden();
        orden.setFecha(LocalDateTime.now());
        orden.setNombreCliente(request.getNombreCliente());
        orden.setEmailCliente(request.getEmailCliente());
        orden.setTelefonoCliente(request.getTelefonoCliente());
        orden.setDireccionObra(request.getDireccionObra());
        orden.setObservaciones(request.getObservaciones());

        double totalCalculado = 0.0;

        for (ItemOrdenDTO itemDto : request.getItems()) {
            Producto producto = productoRepository.findById(itemDto.getProductoId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Producto o servicio no encontrado con ID: " + itemDto.getProductoId()));

            int cantidad = (itemDto.getCantidad() != null && itemDto.getCantidad() > 0)
                    ? itemDto.getCantidad()
                    : 1;

            String tipo = (producto.getTipo() != null) ? producto.getTipo().toUpperCase() : "SERVICIO";

            // Solo valida y descuenta stock si es un PRODUCTO físico
            if ("PRODUCTO".equals(tipo)) {
                int stockActual = (producto.getStock() != null) ? producto.getStock() : 0;
                if (stockActual < cantidad) {
                    throw new IllegalArgumentException("Stock insuficiente para: " + producto.getNombre());
                }
                producto.setStock(stockActual - cantidad);
                productoRepository.save(producto);
            }

            double precioUnitario = (producto.getPrecio() != null) ? producto.getPrecio() : 0.0;
            totalCalculado += precioUnitario * cantidad;

            DetalleOrden detalle = new DetalleOrden();
            detalle.setOrden(orden);
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(precioUnitario);

            orden.getDetalles().add(detalle);
        }

        orden.setTotal(totalCalculado);
        orden.setEstado(request.isPagarConMercadoPago() ? "PENDIENTE_PAGO" : "PRESUPUESTO_SOLICITADO");

        return ordenRepository.save(orden);
    }
}