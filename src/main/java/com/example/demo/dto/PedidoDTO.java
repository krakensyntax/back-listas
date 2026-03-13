package com.example.demo.dto;

import com.example.demo.entity.Pedido;

public class PedidoDTO {
//para un post no necesitas un id
//	private long id_pedido;
	private int num_pedido;
	private String nom_pedido;

	public PedidoDTO() {
	}

	public PedidoDTO(Pedido pedido) {

		super();
		this.num_pedido = pedido.getNum_pedido();
		this.nom_pedido = pedido.getNom_pedido();

	}

//	public long getId_pedido() {
//		return id_pedido;
//	}


	public int getNum_pedido() {
		return num_pedido;
	}

	public void setNum_pedido(int num_pedido) {
		this.num_pedido = num_pedido;
	}

	public String getNom_pedido() {
		return nom_pedido;
	}

//	public void setId_pedido(long id_pedido) {
//		this.id_pedido = id_pedido;
//	}



	public void setNom_pedido(String nom_pedido) {
		this.nom_pedido = nom_pedido;
	}

}