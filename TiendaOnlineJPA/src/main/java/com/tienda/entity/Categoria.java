package com.tienda.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String nombre;

    @ManyToMany(mappedBy="categorias")
    private Set<Producto> productos = new HashSet<>();

    // getters and setters
    public Long getId(){return id;}
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
}
