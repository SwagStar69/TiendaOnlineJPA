package com.tienda.service;

import com.tienda.dto.CreatePedidoDto;
import com.tienda.entity.*;
import com.tienda.repository.ClienteRepository;
import com.tienda.repository.PedidoRepository;
import com.tienda.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;

    public PedidoService(PedidoRepository pedidoRepo, ClienteRepository clienteRepo, ProductoRepository productoRepo){
        this.pedidoRepo=pedidoRepo; this.clienteRepo=clienteRepo; this.productoRepo=productoRepo;
    }

    @Transactional
    public Pedido crearPedido(Long clienteId, CreatePedidoDto dto){
        Cliente cliente = clienteRepo.findById(clienteId).orElseThrow();
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado("NUEVO");

        BigDecimal total = BigDecimal.ZERO;
        for (CreatePedidoDto.ItemDto it : dto.items()){
            Producto p = productoRepo.findById(it.productoId()).orElseThrow();
            if (p.getStock() < it.cantidad()) throw new RuntimeException("Stock insuficiente");
            p.setStock(p.getStock() - it.cantidad());
            ItemPedido item = new ItemPedido();
            item.setProducto(p);
            item.setCantidad(it.cantidad());
            item.setPrecioUnitario(p.getPrecio());
            pedido.addItem(item);
            total = total.add(p.getPrecio().multiply(java.math.BigDecimal.valueOf(it.cantidad())));
        }
        pedido.setTotal(total);
        return pedidoRepo.save(pedido);
    }
}
