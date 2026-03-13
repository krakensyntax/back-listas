package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_producto;
    private String nombre_prod;
    private Double precio;

    @OneToMany(mappedBy = "producto", cascade=CascadeType.ALL)
    private List<ProductoPedido> detalles = new ArrayList<ProductoPedido>();

    public Producto() {
    }

    public Producto(long id_producto, String nombre_prod, Double precio, List<ProductoPedido> detalles) {
        this.id_producto = id_producto;
        this.nombre_prod = nombre_prod;
        this.precio = precio;
        this.detalles = detalles;
    }

    public Producto(String nombreProd, Double precio) {
        this.nombre_prod = nombreProd;
        this.precio = precio;
    }

    public long getId_producto() {
        return id_producto;
    }

    public String getNombre_prod() {
        return nombre_prod;
    }

    public Double getPrecio() {
        return precio;
    }



    public void setId_producto(long id_producto) {
        this.id_producto = id_producto;
    }

    public void setNombre_prod(String nombre_prod) {
        this.nombre_prod = nombre_prod;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public List<ProductoPedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<ProductoPedido> detalles) {
        this.detalles = detalles;
    }
}

