package com.mitiendaonline.repository;

import com.mitiendaonline.entity.Producto;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Page<Producto> findByCategoriasNombre(String nombre, Pageable pageable);
}
