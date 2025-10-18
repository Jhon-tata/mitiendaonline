package com.mitiendaonline.repository;

import com.mitiendaonline.entity.ItemPedido;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
    Optional<ItemPedido> findByPedidoIdAndProductoId(Long pedidoId, Long productoId);
}
