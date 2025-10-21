package com.tienda.service;

import com.tienda.dto.CreateProductoDto;
import com.tienda.entity.Categoria;
import com.tienda.entity.Producto;
import com.tienda.repository.CategoriaRepository;
import com.tienda.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;

    public ProductoService(ProductoRepository productoRepo, CategoriaRepository categoriaRepo){
        this.productoRepo=productoRepo; this.categoriaRepo=categoriaRepo;
    }

    @Transactional
    public Producto crearProducto(CreateProductoDto dto){
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setPrecio(dto.precio());
        p.setStock(dto.stock());
        return productoRepo.save(p);
    }

    @Transactional
    public Producto asignarCategorias(Long productoId, java.util.List<String> nombres){
        Producto p = productoRepo.findById(productoId).orElseThrow();
        for (String nom : nombres){
            Categoria cat = categoriaRepo.findByNombre(nom).orElseGet(() -> {
                Categoria c = new Categoria();
                c.setNombre(nom);
                return categoriaRepo.save(c);
            });
            p.getCategorias().add(cat);
        }
        return productoRepo.save(p);
    }
}
