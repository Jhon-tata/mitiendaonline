# mi-tienda-online

Proyecto Spring Boot (Java 17, Maven) ejemplo de relaciones JPA:
- OneToOne (Cliente - Direccion)
- OneToMany / ManyToOne (Cliente - Pedido)
- ManyToMany "puro" (Producto - Categoria)
- ManyToMany con entidad intermedia (Pedido - ItemPedido - Producto)

Cómo correr:
1. `mvn spring-boot:run`
2. H2 Console: http://localhost:8080/h2-console (jdbc url: jdbc:h2:mem:mi_tienda)

Endpoints ejemplos:
- POST /api/clientes
- POST /api/productos
- POST /api/productos/{id}/categorias
- POST /api/pedidos/cliente/{clienteId}
- GET /api/pedidos/{id}
- PUT /api/pedidos/{id}/estado?valor=ENVIADO

