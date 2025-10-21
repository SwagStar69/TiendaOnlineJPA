package com.tienda.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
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

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidos = new ArrayList<>();

    public void setDireccion(Direccion d) {
        this.direccion = d;
        if (d != null) d.setCliente(this);
    }

    // getters and setters
    public Long getId(){return id;}
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public Direccion getDireccion(){return direccion;}
    public List<Pedido> getPedidos(){return pedidos;}
}
