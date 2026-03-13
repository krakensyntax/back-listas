package com.example.demo.vm;

import com.example.demo.entity.Pedido;
import com.example.demo.entity.ProductoPedido;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class PedidoConDetallesVM {

    private Long id_pedido;
    private Integer num_pedido;
    private String nom_pedido;

    private List<ProdPedVM> detalles;

    public PedidoConDetallesVM(Long id_pedido, Integer num_pedido, String nom_pedido, List<ProdPedVM> detalles) {
        this.id_pedido = id_pedido;
        this.num_pedido = num_pedido;
        this.nom_pedido = nom_pedido;
        this.detalles = detalles;
    }

    public PedidoConDetallesVM(Pedido p) {
        this.id_pedido = p.getId_pedido();
        this.num_pedido = p.getNum_pedido();
        this.nom_pedido = p.getNom_pedido();
        this.detalles = new ArrayList<>();


        for (ProductoPedido detalle : p.getDetalles()) {
            ProductoPedidoExtVM vmDetalle = new ProductoPedidoExtVM(detalle);
            this.detalles.add(vmDetalle);
        }
    }

    public Long getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Long id_pedido) {
        this.id_pedido = id_pedido;
    }

    public Integer getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(Integer num_pedido) {
        this.num_pedido = num_pedido;
    }

    public String getNom_pedido() {
        return nom_pedido;
    }

    public void setNom_pedido(String nom_pedido) {
        this.nom_pedido = nom_pedido;
    }

    public List<ProdPedVM> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<ProdPedVM> detalles) {
        this.detalles = detalles;
    }
}
