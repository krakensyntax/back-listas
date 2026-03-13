package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.demo.dto.PedidoConDetallesDTO;
import com.example.demo.dto.ProductoPedidoDTO;
import com.example.demo.entity.Producto;
import com.example.demo.entity.ProductoPedido;
import com.example.demo.entity.ProductoPedidoId;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.vm.PedidoConDetallesVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.PedidoDTO;
import com.example.demo.dto.PedidoDTOPut;
import com.example.demo.entity.Pedido;
import com.example.demo.repository.PedidoRepository;

import com.example.demo.vm.PedidoExtendedVm;
import com.example.demo.vm.PedidoVacioVM;

import jakarta.validation.Valid;

@Service
public class PedidoService {
	
	@Autowired
	private PedidoRepository pedRepo;
	@Autowired
	private ProductoRepository productoRepo;
	/*-----------crear--------------*/
	public List<Pedido> crearPedidos(List<PedidoDTO> dtoPedidos){

		return (List<Pedido>) pedRepo.saveAll(dtoPedidos.stream().map(p -> new Pedido(p.getNom_pedido(),p.getNum_pedido())).toList());
		
	}
	public Pedido crearPedido(@Valid  PedidoDTO dtoPedido) {
		//creo pedido
		return pedRepo.save(new Pedido(dtoPedido.getNom_pedido(),dtoPedido.getNum_pedido()));

	}
	public void crearPedConDetalles(PedidoConDetallesDTO dtoPedConDetalles) {
		//creo pedido
		Pedido pedido = crearPedido(new PedidoDTO(new Pedido(dtoPedConDetalles.getNom_pedido(),dtoPedConDetalles.getNum_pedido())));
		//voy asignando cosas utilizando datos que me han pasado por DTO

		List<ProductoPedido> detalles = dtoPedConDetalles.getProdPedDTO().stream().map(d -> {
			Producto p = productoRepo.findById(d.getId_producto()).orElseThrow(() -> new RuntimeException("No existe el producto "+d.getId_producto()));
			ProductoPedidoId idComp = new ProductoPedidoId(pedido.getId_pedido(),p.getId_producto());
			ProductoPedido pP = new ProductoPedido(idComp,pedido,p,d.getCantidad(),d.getPrecio_unitario());
			pedido.getDetalles().add(pP);
			p.getDetalles().add(pP);
			return pP;
		}).toList();
		pedido.setDetalles(detalles);
		pedRepo.save(pedido);
//		ProductoPedido detalle = new ProductoPedido();
//		for (ProductoPedidoDTO pP : dtoPedConDetalles.getProdPedDTO()){
//			Producto p = productoRepo.findById(pP.getId_producto()).orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
//			ProductoPedidoId idCompuesto = new ProductoPedidoId(pedido.getId_pedido(),p.getId_producto());
//
//			detalle.setId(idCompuesto);
//			detalle.setProducto(p);
//			detalle.setPedido(pedido);
//			detalle.setCantidad(pP.getCantidad());
//			detalle.setPrecio_unitario(pP.getPrecio_unitario());
//
//			detalles.add(detalle);
//		}
//		pedido.setDetalles(detalles);
//
//		pedRepo.save(pedido);


	}
	public List<PedidoVacioVM> mostrarPedidos(){

		return ((ArrayList<Pedido>) pedRepo.findAll())
				.stream()
				.map(PedidoVacioVM::new).toList();
			
	}
	
	public List<PedidoExtendedVm> mostrarPedidoss(){

		return ((ArrayList<Pedido>) pedRepo.findAll()).stream().map(PedidoExtendedVm::new).toList();
			
	}
	public PedidoExtendedVm mostrarPedidoPorId(long id){

			return new PedidoExtendedVm(pedRepo.findById(id)
					.orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado")));
			
	}
	public PedidoVacioVM mostrarPedidoPorIdd(long id){

			return new PedidoVacioVM( pedRepo.findById(id)
					.orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado")));
			
	}
	public List<PedidoConDetallesVM> mostrarPedidosConDetalles() {
//		List<Pedido> pedidos = ;
//		List<PedidoConDetallesVM> vms = new ArrayList<>();
//
//		for (Pedido pedido : pedidos) {
//			PedidoConDetallesVM pedDet =  new PedidoConDetallesVM(pedido);
//			vms.add(pedDet);
//		}
		return ((List<Pedido>) pedRepo.findAll()).stream().map(PedidoConDetallesVM::new).toList();
	}
/*----------------modificar--------------------*/
	public Pedido modificarPedido(@Valid long id, PedidoDTO pedidoDTO) {
		Pedido pedido = pedRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));

		pedido.setNom_pedido(pedidoDTO.getNom_pedido());
		pedido.setNum_pedido(pedidoDTO.getNum_pedido());
		return pedRepo.save(pedido);
	}
	public List<Pedido> modificarPedidos(List<PedidoDTOPut> dtoPedPut) {

		Map<Long, Pedido> mapa = ((List<Pedido>) pedRepo.findAllById(dtoPedPut
				.stream()
				.map(PedidoDTOPut::getId_pedido)
				.toList()))
				.stream()
				.collect(Collectors.toMap(Pedido::getId_pedido, ped -> ped));

		List<Pedido> pedidos = dtoPedPut
				.stream()
				.map(p -> {
					Pedido pedido = mapa.get(p.getId_pedido());
					if (pedido == null) {
						pedido.setNum_pedido(p.getNum_pedido());
						pedido.setNom_pedido(p.getNom_pedido());
					}
					return pedido;
				}).toList();


//		for (PedidoDTOPut pedidoDto : dtoPedPut) {
//			Pedido p = mapa.get(pedidoDto.getId_pedido());
//
//			p.setCliente(null);
//			p.setDetalles(p.getDetalles());
//			p.setNom_pedido(pedidoDto.getNom_pedido());
//			p.setNum_pedido(pedidoDto.getNum_pedido());
//
//			pedidosActualizados.add(p);
//
//
 //		}
		pedRepo.saveAll(pedidos);
		return pedidos;
	}
	/*------------eliminar-------------*/
	public void eliminarPorId(long id) {

		pedRepo.deleteById(id);

	}
	public void eliminarPorIdMasivo(List<PedidoDTOPut> pedDTO) {
		List<Long> ids = pedDTO.stream().map(PedidoDTOPut::getId_pedido).toList();
		
		pedRepo.deleteAllById(ids);
		
	}


}
