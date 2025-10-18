package com.mitiendaonline.controller;

import com.mitiendaonline.entity.*;
import com.mitiendaonline.dto.*;
import com.mitiendaonline.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;
    private final com.mitiendaonline.repository.ProductoRepository productoRepository;

    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<?> crearPedido(@PathVariable Long clienteId, @RequestBody PedidoDTO dto) {
        Pedido p = new Pedido();
        p.setFecha(java.time.LocalDateTime.now());
        p.setEstado("NUEVO");
        p.setTotal(java.math.BigDecimal.ZERO);
        com.mitiendaonline.entity.Cliente c = new com.mitiendaonline.entity.Cliente();
        c.setId(clienteId);
        p.setCliente(c);

        java.util.List<ItemPedido> items = dto.getItems().stream().map(itdto -> {
            ItemPedido it = new ItemPedido();
            com.mitiendaonline.entity.Producto prod = new com.mitiendaonline.entity.Producto();
            prod.setId(itdto.getProductoId());
            it.setProducto(prod);
            it.setCantidad(itdto.getCantidad());
            it.setPrecioUnitario(itdto.getPrecioUnitario());
            return it;
        }).collect(Collectors.toList());
        p.setItems(items);
        Pedido saved = pedidoService.crearPedido(p);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPedido(@PathVariable Long id) {
        return pedidoService.findWithItems(id)
                .map(p -> ResponseEntity.ok(p))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestParam String valor) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, valor));
    }
}
