package com.example.demo.vm;

import com.example.demo.entity.Cliente;
import com.example.demo.entity.Pedido;

public class PedidoExtendedVm extends PedidoVM {
	
	private ClienteVM clienteVm;

	public PedidoExtendedVm(Pedido p,ClienteVM clienteVm) {
		super(p);
		this.clienteVm = clienteVm;
	}
	
	

	public PedidoExtendedVm() {
		super();
	}



	public PedidoExtendedVm(Pedido p) {
		super(p);
		
		Cliente cliente = p.getCliente();
		
		clienteVm = new ClienteVM(cliente);
	}



	public ClienteVM getClienteVm() {
		return clienteVm;
	}

	public void setClienteVm(ClienteVM clienteVm) {
		this.clienteVm = clienteVm;
	}
	
	
}
