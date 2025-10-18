package com.mitiendaonline.repository;

import com.mitiendaonline.entity.Pedido;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    @EntityGraph(attributePaths = {"items","items.producto"})
    Optional<Pedido> findWithItemsById(Long id);
}
