package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.demo.entity.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.entity.Producto;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.vm.ClienteVM;
import com.example.demo.vm.ProductoVM;

import jakarta.validation.Valid;

@Service
public class ProductoService {
	
	@Autowired
	private ProductoRepository prodRepo;
	
	public List<Producto> crearProductos(List<ProductoDTO> dtoProductos) {
//		List<Producto> productos = ;

//		for (ProductoDTO productoDto : dtoProductos) {
//			Producto producto = new Producto();
//
//			producto.setId_producto(productoDto.getId_producto());
//			producto.setNombre_prod(productoDto.getNombre_prod());
//			producto.setPrecio(productoDto.getPrecio());
//
//
//			productos.add(producto);
//		}
		return  (List<Producto>) prodRepo.saveAll(dtoProductos.stream().map(dto -> new Producto(dto.getNombre_prod(),dto.getPrecio())).toList());
		
	}
	
	public Producto crearProducto(ProductoDTO dtoProducto) {
		//Producto producto = ;
		//		Producto producto = new Producto();
//		producto.setId_producto(dtoProducto.getId_producto());
//		producto.setNombre_prod(dtoProducto.getNombre_prod());
//		producto.setPrecio(dtoProducto.getPrecio());
//		producto = prodRepo.save(producto);
//		return producto;
		return prodRepo.save(new Producto(dtoProducto.getNombre_prod(),dtoProducto.getPrecio()));
	}


	public List<ProductoVM> mostrarProductos() {

//		ArrayList<Producto> productos = (ArrayList<Producto>) prodRepo.findAll();
//		ArrayList<ProductoVM> productosVM = new ArrayList<ProductoVM>();
//		for (Producto producto : productos) {
//			ProductoVM prodVm = new ProductoVM(producto);
//			productosVM.add(prodVm);
//
//		}
//
		return ((ArrayList<Producto>) prodRepo.findAll()).stream().map(ProductoVM::new).toList();
	}

	
	public ProductoVM mostrarProductoPorId(long id) {
		//Producto productoPorid = prodRepo.findById(id)
				//.orElseThrow(() -> new IllegalArgumentException("Producto no existe"));
	//	ProductoVM productoVM = new ProductoVM(productoPorid);
		return new ProductoVM(prodRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Producto no existe")));
	}

	public Producto modificarProducto(ProductoDTO productoDTO) {
		Producto pMod = prodRepo.findById(productoDTO.getId_producto())
				.orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
		
		
		pMod.setNombre_prod(productoDTO.getNombre_prod());
		pMod.setPrecio(productoDTO.getPrecio());
		
		pMod = prodRepo.save(pMod);
		return pMod;
	}
	public void modificarProductos(List<ProductoDTO> prodsDTO) {
		
		List<Long> ids = prodsDTO.stream().map(ProductoDTO::getId_producto).toList();
		List<Producto> productosExistentes = (List<Producto>) prodRepo.findAllById(ids);
		
		Map<Long, Producto> mapa = productosExistentes.stream().collect(Collectors.toMap(Producto::getId_producto, prod -> prod));

		prodsDTO.forEach(dto -> {
			Producto pMod = mapa.get(dto.getId_producto());
			pMod.setNombre_prod(dto.getNombre_prod());
			pMod.setPrecio(dto.getPrecio());

		});

//		List<Producto> prodActualizados = new ArrayList<Producto>();
//		for (ProductoDTO productoDTO : prodsDTO) {
//			Producto p = mapa.get(productoDTO.getId_producto());
//			p.setNombre_prod(productoDTO.getNombre_prod());
//			p.setPrecio(productoDTO.getPrecio());
//
//			prodActualizados.add(p);
//
//		}
		prodRepo.saveAll(mapa.values());
		
		
	}

	public void eliminarPorId(long id) {
		
		prodRepo.deleteById(id);
		
	}

	public void eliminarPorIdMasivo(List<ProductoDTO> prodDto) {
		
		List<Long> ids = prodDto.stream().map(ProductoDTO::getId_producto).toList();
		
		prodRepo.deleteAllById(ids);
		
	}



}
