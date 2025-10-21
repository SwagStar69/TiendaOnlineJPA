package com.tienda.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    @Column(nullable=false)
    private String estado;

    @Column(nullable=false)
    private BigDecimal total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="cliente_id", nullable=false)
    private Cliente cliente;

    @OneToMany(mappedBy="pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> items = new ArrayList<>();

    public void addItem(ItemPedido it){
        items.add(it);
        it.setPedido(this);
    }

    public void removeItem(ItemPedido it){
        items.remove(it);
        it.setPedido(null);
    }

    // getters and setters
    public Long getId(){return id;}
    public LocalDateTime getFecha(){return fecha;}
    public void setFecha(LocalDateTime f){this.fecha=f;}
    public String getEstado(){return estado;}
    public void setEstado(String e){this.estado=e;}
    public java.math.BigDecimal getTotal(){return total;}
    public void setTotal(java.math.BigDecimal t){this.total=t;}
    public Cliente getCliente(){return cliente;}
    public void setCliente(Cliente c){this.cliente=c;}
    public List<ItemPedido> getItems(){return items;}
}
