package com.example.demo.dto;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.vm.ProductoVM;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ClientePedidoProductoDTO {
	// private Long id;
	private String nombre;
	private String apellidos;
	@JsonProperty("pedidos")
	private List<PedidoConDetallesDTO> pedidos;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public List<PedidoConDetallesDTO> getPedidos() {
		return pedidos;
	}

	public void setPedidos(List<PedidoConDetallesDTO> pedidos) {
		this.pedidos = pedidos;
	}
}
