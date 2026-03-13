package com.example.demo.vm;

import java.util.ArrayList;

import com.example.demo.entity.Pedido;
import com.example.demo.entity.ProductoPedido;

public class PedidoVM {
	
	private Long id_pedido;
	private Integer num_pedido;
	private String nom_pedido;
	
	private ArrayList<ProductoPedidoExtVM> detalles = new ArrayList<ProductoPedidoExtVM>();
	
	
	public ArrayList<ProductoPedidoExtVM> getDetalles() {
		return detalles;
	}
	public void setProd(ArrayList<ProductoPedidoExtVM> detalles) {
		this.detalles = detalles;
	}
	public PedidoVM() {
		
	}
	public PedidoVM(Long id_pedido,Integer num_pedido,String nom_pedido,ArrayList<ProductoPedidoExtVM> detalles) {
		this.id_pedido=id_pedido;
		this.num_pedido=num_pedido;
		this.nom_pedido=nom_pedido;
		this.detalles=detalles;
	}
	
	public PedidoVM(Pedido pedido) {
		super();
		this.id_pedido= pedido.getId_pedido();
		this.num_pedido=pedido.getNum_pedido();
		this.nom_pedido=pedido.getNom_pedido();
		this.detalles= new ArrayList<ProductoPedidoExtVM>();
		
		for (ProductoPedido p : pedido.getDetalles()) {
			ProductoPedidoExtVM vm = new ProductoPedidoExtVM(p);
			this.detalles.add(vm);
		}
		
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
	
	public void setId_pedido(Long id) {
		this.id_pedido = id;
	}
	public void setNum_pedido(Integer num_pedido) {
		this.num_pedido = num_pedido;
	}
	public void setNom_pedido(String nom_pedido) {
		this.nom_pedido = nom_pedido;
	}
	
	
	

}
