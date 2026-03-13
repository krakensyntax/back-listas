package com.example.demo.dto;

public class ProductoPedidoDTO {
	
	private long id_producto;
	private long id_pedido;
	private Integer cantidad;
	private Double precio_unitario;
	
	public long getId_producto() {
		return id_producto;
	}
	public long getId_pedido() {
		return id_pedido;
	}
	public Integer getCantidad() {
		return cantidad;
	}
	public Double getPrecio_unitario() {
		return precio_unitario;
	}
	public void setId_producto(long id_producto) {
		this.id_producto = id_producto;
	}
	public void setId_pedido(long id_pedido) {
		this.id_pedido = id_pedido;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	public void setPrecio_unitario(Double precio_unitario) {
		this.precio_unitario = precio_unitario;
	}
}
