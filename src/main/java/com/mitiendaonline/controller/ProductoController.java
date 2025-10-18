package com.mitiendaonline.controller;

import com.mitiendaonline.entity.*;
import com.mitiendaonline.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;
    private final com.mitiendaonline.repository.ProductoRepository productoRepository;

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto p) {
        return ResponseEntity.ok(productoService.crearProducto(p));
    }

    @PostMapping("/{id}/categorias")
    public ResponseEntity<Producto> asignarCategorias(@PathVariable Long id, @RequestBody Set<String> categorias) {
        return ResponseEntity.ok(productoService.asignarCategorias(id, categorias));
    }

    @GetMapping
    public ResponseEntity<Page<Producto>> listarPorCategoria(@RequestParam(required = false) String categoria,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size) {
        if (categoria == null) {
            return ResponseEntity.ok(productoRepository.findAll(org.springframework.data.domain.PageRequest.of(page,size)));
        }
        return ResponseEntity.ok(productoService.listarPorCategoria(categoria, page, size));
    }
}
