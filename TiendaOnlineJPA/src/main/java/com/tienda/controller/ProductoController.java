package com.tienda.controller;

import com.tienda.dto.CreateProductoDto;
import com.tienda.entity.Producto;
import com.tienda.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service){this.service=service;}

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody CreateProductoDto dto){
        return ResponseEntity.ok(service.crearProducto(dto));
    }

    @PostMapping("/{id}/categorias")
    public ResponseEntity<Producto> asignarCategorias(@PathVariable Long id, @RequestBody List<String> categorias){
        return ResponseEntity.ok(service.asignarCategorias(id, categorias));
    }
}
