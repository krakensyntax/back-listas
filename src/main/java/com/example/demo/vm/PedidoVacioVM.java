package com.example.demo.vm;

import com.example.demo.entity.Pedido;

public class PedidoVacioVM {
	
	private Long id_pedido;
	private Integer num_pedido;
	private String nom_pedido;
	
	
	public PedidoVacioVM(Long id_pedido, Integer num_pedido, String nom_pedido) {
		super();
		this.id_pedido = id_pedido;
		this.num_pedido = num_pedido;
		this.nom_pedido = nom_pedido;
	}
	
	public PedidoVacioVM(Pedido p) {
		super();
		this.id_pedido=p.getId_pedido();
		this.num_pedido=p.getNum_pedido();
		this.nom_pedido=p.getNom_pedido();
		
	}

	public Long getId_pedido() {
		return id_pedido;
	}
	public Integer getNum_pedido() {
		return num_pedido;
	}
	public String getNom_pedido() {
		return nom_pedido;
	}
	public void setId_pedido(Long id_pedido) {
		this.id_pedido = id_pedido;
	}
	public void setNum_pedido(Integer num_pedido) {
		this.num_pedido = num_pedido;
	}
	public void setNom_pedido(String nom_pedido) {
		this.nom_pedido = nom_pedido;
	}
	
}
