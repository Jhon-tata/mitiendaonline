package com.mitiendaonline.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nombre;

    @Column(nullable=false, unique=true)
    private String email;

    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Direccion direccion;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Pedido> pedidos = new ArrayList<>();

    public void setDireccion(Direccion d) {
        this.direccion = d;
        if (d != null) d.setCliente(this);
    }

    public void addPedido(Pedido p) {
        pedidos.add(p);
        p.setCliente(this);
    }

    public void removePedido(Pedido p) {
        pedidos.remove(p);
        p.setCliente(null);
    }
}
