# TiendaOnlineJPA

Proyecto de ejemplo Spring Boot 3 + JPA (H2) preparado para Java 17.

## Ejecutar
- Abrir en IntelliJ como proyecto Maven.
- Ejecutar `com.tienda.TiendaOnlineJpaApplication`.
- El servidor corre en `http://localhost:8083`.
- H2 Console: `http://localhost:8083/h2-console` (jdbc:h2:mem:tienda)

## Endpoints principales
- POST /clientes
- POST /productos
- POST /productos/{id}/categorias
- POST /pedidos/clientes/{clienteId}
- GET /pedidos/{id}

Ejemplos de peticiones en el README original (usa Postman o curl).
