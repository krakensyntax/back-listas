package com.example.demo.dto;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
//clase para un post
public class ClientePedidoDTO {
   // private Long id;
    private String nombre;
    private String apellidos;
    @JsonProperty("pedidos")
    private List<PedidoDTOPut> pedidos;
    
//    
//	public Long getId() {
//		return id;
//	}
	public String getNombre() {
		return nombre;
	}
	public String getApellidos() {
		return apellidos;
	}
	
//	public void setId(Long id) {
//		this.id = id;
//	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public List<PedidoDTOPut> getPedidos() {
		return pedidos;
	}

	public void setPedidos(List<PedidoDTOPut> pedidos) {
		this.pedidos = pedidos;
	}
}

