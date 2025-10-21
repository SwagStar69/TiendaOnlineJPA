package com.tienda.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "direcciones")
public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String calle;
    private String ciudad;
    private String pais;
    private String zip;

    @OneToOne
    @JoinColumn(name = "cliente_id", unique = true)
    private Cliente cliente;

    public void setCliente(Cliente c) { this.cliente = c; }

    // getters and setters
    public Long getId(){return id;}
    public String getCalle(){return calle;}
    public void setCalle(String c){this.calle=c;}
    public String getCiudad(){return ciudad;}
    public void setCiudad(String c){this.ciudad=c;}
    public String getPais(){return pais;}
    public void setPais(String p){this.pais=p;}
    public String getZip(){return zip;}
    public void setZip(String z){this.zip=z;}
}
