package com.mitiendaonline.repository;

import com.mitiendaonline.entity.Cliente;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByEmail(String email);
    @EntityGraph(attributePaths = "direccion")
    List<Cliente> findAll();
}
