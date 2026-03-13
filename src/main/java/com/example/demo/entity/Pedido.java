package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_pedido;
    private Integer num_pedido;
    private String nom_pedido;

    @ManyToOne
    @JoinColumn(name = "id")
    private Cliente cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductoPedido> detalles = new ArrayList<>();


    public Pedido(String nomPedido, Integer numPedido, Cliente cliente) {
        this.nom_pedido = nomPedido;
        this.num_pedido = numPedido;
        this.cliente = cliente;
    }

    public Pedido(String nomPedido, Integer numPedido) {
        this.nom_pedido = nomPedido;
        this.num_pedido = numPedido;
    }

    public List<ProductoPedido> getDetalles() {
        return detalles;
    }
    public void setDetalles(List<ProductoPedido> detalles) {
        this.detalles = detalles;
    }
    public Pedido() {
        super();
    }
    public Long getId_pedido() {
        return id_pedido;
    }
    public Integer getNum_pedido() {
        return num_pedido;
    }
    public String getNom_pedido() {
        return nom_pedido;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setId_pedido(Long id_pedido) {
        this.id_pedido = id_pedido;
    }
    public void setNum_pedido(Integer num_pedido) {
        this.num_pedido = num_pedido;
    }
    public void setNom_pedido(String nom_pedido) {
        this.nom_pedido = nom_pedido;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    @Override
    public String toString() {
        return "Pedido [id_pedido=" + id_pedido + ", num_pedido=" + num_pedido + ", nom_pedido=" + nom_pedido
                + ", cliente=" + cliente + "]";
    }





}

