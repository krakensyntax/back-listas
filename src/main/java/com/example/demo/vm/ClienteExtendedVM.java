package com.example.demo.vm;

import java.util.ArrayList;

import com.example.demo.entity.Cliente;
import com.example.demo.entity.Pedido;

public class ClienteExtendedVM extends ClienteVM {
	
	private ArrayList<PedidoVM> pedidos=new ArrayList<PedidoVM>();
//	public ClienteExtendedVM(Cliente c,ArrayList<PedidoVM> pedidos) {
//		super(c);
//		this.pedidos = pedidos;
//	}

	public ClienteExtendedVM(Cliente c) {
		super(c);	
			for (Pedido p : c.getPedidos()) {
				pedidos.add(new PedidoVM(p)); 
			} 
		}
	
	public ClienteExtendedVM() {
	super();
}

	public ArrayList<PedidoVM> getPedidos() {
		return pedidos;
	}

	public void setPedidos(ArrayList<PedidoVM> pedidos) {
		this.pedidos = pedidos;
	}
}


