package com.example.demo.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class ProductoPedidoId implements Serializable {
    private Long id_pedido;
    private Long id_producto;


    public ProductoPedidoId() {
    }
    public ProductoPedidoId(Long id_pedido, Long id_producto) {
        super();
        this.id_pedido = id_pedido;
        this.id_producto = id_producto;
    }
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if(!(o instanceof ProductoPedidoId)) return false;
        ProductoPedidoId that = (ProductoPedidoId) o;
        return Objects.equals(id_pedido,that.id_pedido) && Objects.equals(id_producto,that.id_producto);


    }
    @Override
    public int hashCode() {
        return Objects.hash(id_pedido,id_producto);
    }
    public Long getId_pedido() {
        return id_pedido;
    }
    public Long getId_producto() {
        return id_producto;
    }
    public void setId_pedido(Long id_pedido) {
        this.id_pedido = id_pedido;
    }
    public void setId_producto(Long id_producto) {
        this.id_producto = id_producto;
    }
    @Override
    public String toString() {
        return "ProductoPedidoId [id_pedido=" + id_pedido + ", id_producto=" + id_producto + "]";
    }


}

