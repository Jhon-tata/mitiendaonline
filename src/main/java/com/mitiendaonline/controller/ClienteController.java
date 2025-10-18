package com.mitiendaonline.controller;

import com.mitiendaonline.entity.*;
import com.mitiendaonline.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private final com.mitiendaonline.repository.ClienteRepository clienteRepository;
    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody Cliente cliente) {
        Cliente saved = clienteService.crearClienteConDireccion(cliente);
        return ResponseEntity.ok(saved);
    }
}
