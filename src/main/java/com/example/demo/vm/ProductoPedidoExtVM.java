package com.example.demo.vm;

import com.example.demo.entity.ProductoPedido;

public class ProductoPedidoExtVM extends ProdPedVM {
	
	private long id_producto;
	private String nombre_prod;
	private Integer cantidad;
	private Double precio_unitario;
	
	public ProductoPedidoExtVM(ProductoPedido p) {
		super(p);
		this.id_producto=p.getProducto().getId_producto();
		this.nombre_prod=p.getProducto().getNombre_prod();
		this.cantidad=p.getCantidad();
		this.precio_unitario=p.getPrecio_unitario();
	}
	
	public long getId_producto() {
		return id_producto;
	}
	
	public String getNombre_prod() {
		return nombre_prod;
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
	public void setNombre_prod(String nombre_prod) {
		this.nombre_prod = nombre_prod;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	public void setPrecio_unitario(Double precio_unitario) {
		this.precio_unitario = precio_unitario;
	}
	
}
