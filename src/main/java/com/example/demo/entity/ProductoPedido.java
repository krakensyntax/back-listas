package com.example.demo.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name="pedido_producto")
public class ProductoPedido {

    @EmbeddedId
    private ProductoPedidoId id;
    @ManyToOne
    @MapsId("id_pedido")
    @JoinColumn(name="id_pedido")
    private Pedido pedido;

    @ManyToOne
    @MapsId("id_producto")
    @JoinColumn(name="id_producto")
    private Producto producto;

    private Integer cantidad;
    private Double precio_unitario;



    public ProductoPedido() {

    }

    public ProductoPedido(long idProducto, long idPedido, Integer cantidad, Double precioUnitario) {
        this.id = new ProductoPedidoId(idProducto,idPedido);
        this.pedido = new Pedido();
        this.producto = new Producto();
        this.cantidad = cantidad;
        this.precio_unitario = precioUnitario;
    }

    public ProductoPedido(ProductoPedidoId idComp, Pedido pedido, Producto producto, Integer cantidad, Double precioUnitario) {
        this.id = idComp;
        this.pedido = pedido;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio_unitario = precioUnitario;
    }


    public ProductoPedidoId getId() {
        return id;
    }
    public void setId(ProductoPedidoId id) {
        this.id = id;
    }
    public Pedido getPedido() {
        return pedido;
    }
    public Producto getProducto() {
        return producto;
    }
    public Integer getCantidad() {
        return cantidad;
    }
    public Double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
    public void setProducto(Producto producto) {
        this.producto = producto;
    }
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    public void setPrecio_unitario(Double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

}

