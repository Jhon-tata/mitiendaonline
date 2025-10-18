package com.mitiendaonline.service;

import com.mitiendaonline.entity.*;
import com.mitiendaonline.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Transactional
    public Producto crearProducto(Producto p) {
        return productoRepository.save(p);
    }

    @Transactional
    public Producto asignarCategorias(Long productoId, Set<String> nombres) {
        Producto p = productoRepository.findById(productoId).orElseThrow();
        for (String nombre : nombres) {
            Categoria cat = categoriaRepository.findByNombre(nombre)
                    .orElseGet(() -> categoriaRepository.save(Categoria.builder().nombre(nombre).build()));
            p.addCategoria(cat);
        }
        return productoRepository.save(p);
    }

    public Page<Producto> listarPorCategoria(String nombre, int page, int size) {
        return productoRepository.findByCategoriasNombre(nombre, PageRequest.of(page,size));
    }
}
