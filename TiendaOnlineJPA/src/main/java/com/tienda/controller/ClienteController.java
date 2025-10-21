package com.tienda.controller;

import com.tienda.dto.CreateClienteDto;
import com.tienda.entity.Cliente;
import com.tienda.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;
    public ClienteController(ClienteService service){this.service=service;}

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody CreateClienteDto dto){
        Cliente c = service.crearCliente(dto);
        return ResponseEntity.ok(c);
    }
}
