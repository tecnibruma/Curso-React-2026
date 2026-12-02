# Tecnibruma — E-Commerce & Solicitud de Presupuestos (React + Spring Boot)

Aplicación full-stack desarrollada para **Tecnibruma Soluciones Informáticas**, orientada a la exhibición de soluciones de domótica y seguridad electrónica, y a la generación de órdenes / solicitudes de presupuesto (`PRESUPUESTO_SOLICITADO`).

## Stack tecnológico

- **Frontend:** React (Vite), JavaScript, CSS
- **Backend:** Java 17, Spring Boot, Spring Data JPA
- **Base de datos:** H2 en memoria (`testdb`) inicializada con `data.sql`
- **Build & control de versiones:** Maven, Git / GitHub

## Arquitectura general

- **Backend (`backend/`):** expone endpoints REST (`/api/productos` y `/api/ordenes/checkout`), modelando las entidades `Producto`, `Orden` y `DetalleOrden`.
- **Frontend (`src/`):** consume el catálogo dinámico con tarjetas interactivas, gestiona el estado del carrito, calcula totales estimados y envía la solicitud de presupuesto con confirmación inmediata en pantalla.

## Cómo ejecutar el proyecto en local

> **Nota:** El frontend desplegado en Vercel requiere tener levantado el backend local en `http://localhost:8080` para cargar el catálogo y registrar órdenes.

### 1. Levantar el backend (Spring Boot)
```bash
cd backend
mvn spring-boot:run