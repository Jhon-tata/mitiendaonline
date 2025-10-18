package com.mitiendaonline.service;

import com.mitiendaonline.entity.*;
import com.mitiendaonline.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final ItemPedidoRepository itemPedidoRepository;

    @Transactional
    public Pedido crearPedido(Pedido pedido) {
        BigDecimal total = BigDecimal.ZERO;
        // ensure unique items per pedido - constraint at DB level will help
        for (ItemPedido it : pedido.getItems()) {
            Producto prod = productoRepository.findById(it.getProducto().getId()).orElseThrow();
            if (prod.getStock() < it.getCantidad()) {
                throw new IllegalArgumentException("Stock insuficiente para producto id=" + prod.getId());
            }
            if (it.getPrecioUnitario() == null) {
                it.setPrecioUnitario(prod.getPrecio());
            }
            prod.setStock(prod.getStock() - it.getCantidad());
            productoRepository.save(prod);
            it.setProducto(prod);
            total = total.add(it.getPrecioUnitario().multiply(BigDecimal.valueOf(it.getCantidad())));
        }
        pedido.setTotal(total);
        pedido.setFecha(LocalDateTime.now());
        if (pedido.getEstado() == null) pedido.setEstado("NUEVO");
        Pedido saved = pedidoRepository.save(pedido);
        return saved;
    }

    @Transactional(readOnly = true)
    public Optional<Pedido> findWithItems(Long id) {
        return pedidoRepository.findWithItemsById(id);
    }

    @Transactional
    public Pedido cambiarEstado(Long id, String nuevoEstado) {
        Pedido p = pedidoRepository.findById(id).orElseThrow();
        if ("CANCELADO".equals(nuevoEstado) && !"ENVIADO".equals(p.getEstado())) {
            for (ItemPedido it : p.getItems()) {
                Producto prod = it.getProducto();
                prod.setStock(prod.getStock() + it.getCantidad());
                productoRepository.save(prod);
            }
        }
        p.setEstado(nuevoEstado);
        return pedidoRepository.save(p);
    }
}
