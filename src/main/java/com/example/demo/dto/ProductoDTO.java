package com.example.demo.dto;

public class ProductoDTO {
	
	private long id_producto;
	private String nombre_prod;
	private Double precio;
	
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
}
