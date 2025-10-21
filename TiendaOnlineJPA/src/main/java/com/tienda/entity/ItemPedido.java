package com.tienda.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="items_pedido",
    uniqueConstraints=@UniqueConstraint(name="uk_pedido_producto", columnNames={"pedido_id","producto_id"}))
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="pedido_id", nullable=false)
    private Pedido pedido;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="producto_id", nullable=false)
    private Producto producto;

    @Column(nullable=false)
    private Integer cantidad;

    @Column(nullable=false)
    private BigDecimal precioUnitario;

    // getters and setters
    public Long getId(){return id;}
    public Pedido getPedido(){return pedido;}
    public void setPedido(Pedido p){this.pedido=p;}
    public Producto getProducto(){return producto;}
    public void setProducto(Producto p){this.producto=p;}
    public Integer getCantidad(){return cantidad;}
    public void setCantidad(Integer c){this.cantidad=c;}
    public BigDecimal getPrecioUnitario(){return precioUnitario;}
    public void setPrecioUnitario(BigDecimal p){this.precioUnitario=p;}
}
