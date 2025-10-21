package com.tienda.controller;

import com.tienda.dto.CreatePedidoDto;
import com.tienda.entity.Pedido;
import com.tienda.repository.PedidoRepository;
import com.tienda.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final PedidoRepository pedidoRepo;
    public PedidoController(PedidoService service, PedidoRepository pedidoRepo){
        this.service=service; this.pedidoRepo=pedidoRepo;
    }

    @PostMapping("/clientes/{clienteId}")
    public ResponseEntity<Pedido> crear(@PathVariable Long clienteId, @RequestBody CreatePedidoDto dto){
        return ResponseEntity.ok(service.crearPedido(clienteId, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtener(@PathVariable Long id){
        return pedidoRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
