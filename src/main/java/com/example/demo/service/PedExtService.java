package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.entity.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Pedido;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.PedidoRepository;
import com.example.demo.vm.ClienteExtendedVM;
import com.example.demo.vm.PedidoVM;



@Service
public class PedExtService {
	
	@Autowired
	private PedidoRepository pedRep;
	private ClienteRepository cliRep;
	
	public PedExtService(ClienteRepository cliRep) {
		this.cliRep=cliRep;
	}
	
	public List<ClienteExtendedVM> obtenerClientesConPedidos() {
		List<Cliente> clientes =  (List<Cliente>) cliRep.findAll();
		List<ClienteExtendedVM> clienteVMLista = new ArrayList<>();
		
		for (Cliente cliente : clientes) {
			
			ClienteExtendedVM cliente2VM = new ClienteExtendedVM(cliente);
			
			List<PedidoVM> pedidosVm = new ArrayList<PedidoVM>();
			
			for (Pedido pedido : cliente.getPedidos()) {
				PedidoVM pedidoVm = new PedidoVM(pedido);
				pedidosVm.add(pedidoVm);
			}
			//cliente2VM.setPedidos(pedidosVm);
			clienteVMLista.add(cliente2VM);
			
			
		}
		
		
		return clienteVMLista;
	}

}
