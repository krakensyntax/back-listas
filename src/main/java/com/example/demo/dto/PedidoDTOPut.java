package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class PedidoDTOPut {
	private long id_pedido;
	private Integer num_pedido;
	private String nom_pedido;
	@JsonProperty("detalles")
	private List<ProductoPedidoDTO> prodPedDTO = new ArrayList<ProductoPedidoDTO>();
	public PedidoDTOPut() {
		super();
	}

	public long getId_pedido() {
		return id_pedido;
	}

	public Integer getNum_pedido() {
		return num_pedido;
	}

	public String getNom_pedido() {
		return nom_pedido;
	}

	public void setId_pedido(long id_pedido) {
		this.id_pedido = id_pedido;
	}

	public void setNum_pedido(Integer num_pedido) {
		this.num_pedido = num_pedido;
	}

	public void setNom_pedido(String nom_pedido) {
		this.nom_pedido = nom_pedido;
	}

	public List<ProductoPedidoDTO> getProdPedDTO() {
		return prodPedDTO;
	}

	public void setProdPedDTO(List<ProductoPedidoDTO> prodPedDTO) {
		this.prodPedDTO = prodPedDTO;
	}
}
