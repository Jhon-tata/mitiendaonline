package com.mitiendaonline.service;

import com.mitiendaonline.entity.*;
import com.mitiendaonline.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;

    @Transactional
    public Cliente crearClienteConDireccion(Cliente cliente) {
        if (cliente.getDireccion() != null) {
            cliente.getDireccion().setCliente(cliente);
        }
        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }
}
