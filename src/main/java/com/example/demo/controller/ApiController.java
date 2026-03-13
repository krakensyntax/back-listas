package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.dto.*;
import com.example.demo.entity.Cliente;
import com.example.demo.service.*;
import com.example.demo.vm.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Pedido;
import com.example.demo.entity.Producto;

import jakarta.validation.Valid;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping(path = { "/api" })
public class ApiController {

	@Autowired
	private PedExtService mainServ;
	@Autowired
	private ClienteService clienteMainService;
	@Autowired
	private PedidoService pedidoMainService;
	@Autowired
	private ProductoService productoMainService;
	@Autowired
	private ProdPedService prodPedService;

	// metodo para cliente=================================================
	// metodo para cliente=================================================
	// metodo para cliente=================================================
	// metodo para cliente=================================================
	@PostMapping("/crearCliente")
	public ClienteVM crearCliente(@Valid @RequestBody ClienteDTO dtoCliente) {
		// crear cliente para llamar al metodo del service que recibe JSON
		Cliente cliente = clienteMainService.crearCliente(dtoCliente);
		return new ClienteVM(cliente);
	}

	@PostMapping("/crearClientes")
	public List<Cliente> crearClientes(@Valid @RequestBody List<ClienteDTO> dtoClientes) {
		// crear cliente para llamar al metodo del service que recibe JSON
		List<Cliente> cliente = clienteMainService.crearClientes(dtoClientes);
		return cliente;
	}

//metodo para cliente
	@GetMapping(path = { "/clientes" })
	public List<ClienteVM> getAllClientes() {
		return clienteMainService.mostrarClientes();
	}

//metodo para cliente
	@GetMapping(path = { "clientes/{id}" })
	public ClienteVM getClientePorId(@PathVariable long id) {
		return clienteMainService.mostrarClientePorId(id);
	}

//metodo para cliente
@PutMapping("clientes/{id}")
public Cliente actualizarCliente(@PathVariable long id, @Valid @RequestBody ClienteDTOPut clienteDTO) {
	return clienteMainService.modificarCliente(id, clienteDTO);
}


	@PutMapping("clientes/modificarMasivo")
	public void actualizarClientes(@Valid @RequestBody List<ClienteDTOPut> clientesDTOPut) {
		clienteMainService.modificarClientes(clientesDTOPut);
	}

//metodo para cliente
	@DeleteMapping("cliente/{id}")
	public void eliminarCliente(@PathVariable long id) {
		clienteMainService.eliminarPorId(id);
	}

	// metodo para cliente
	@DeleteMapping("clientes/eliminarMasivo")
	public void eliminarClientes(@RequestBody List<ClienteDTOPut> cliDTO) {
		clienteMainService.eliminarPorIdMasivo(cliDTO);
	}

// metodo para pedido--------------------------------------------
	// metodo para pedido--------------------------------------------
	// metodo para pedido--------------------------------------------
	// metodo para pedido--------------------------------------------
	
	@PostMapping("/crearPedidos")
	public void crearPedidos(@RequestBody List<PedidoDTO> dtoPedidos) {
		pedidoMainService.crearPedidos(dtoPedidos);
	}

	@PostMapping("/crearPedido")
	public PedidoVM crearPedido(@Valid @RequestBody PedidoDTO dtoPedido) {
		// crear pedido para llamar al metodo del service que recibe JSON
		Pedido pedido = pedidoMainService.crearPedido(dtoPedido);
		return new PedidoVM(pedido);
	}

//metodo para pedido
	@GetMapping(path = { "/pedidos" })
	public List<PedidoVacioVM> getAllPedidos() {
		return pedidoMainService.mostrarPedidos();
	}

	// metodo para pedido
	@GetMapping(path = { "pedidos/{id}" })
	public PedidoVacioVM getPedidoPorId(@PathVariable long id) {
		return pedidoMainService.mostrarPedidoPorIdd(id);
	}

	// metodo para pedido
	@PutMapping("pedido/{id}")
	public Pedido actualizarPedido(@Valid @PathVariable long id, @RequestBody PedidoDTO pedidoDTO) {
		return pedidoMainService.modificarPedido(id, pedidoDTO);
	}

	// metodo para pedido
	@PutMapping("pedidos/modificarMasivo")
	public void actualizarPedidos(@Valid @RequestBody List<PedidoDTOPut> pedidoDTOPut) {
		pedidoMainService.modificarPedidos(pedidoDTOPut);
	}

	// metodo para pedido
	@DeleteMapping("pedido/{id}")
	public void eliminarPedido(@PathVariable long id) {
		pedidoMainService.eliminarPorId(id);
	}
	// metodo para pedido
		@DeleteMapping("pedidos/eliminarMasivo")
		public void eliminarPedidos(@RequestBody List<PedidoDTOPut> pedDTO) {
			pedidoMainService.eliminarPorIdMasivo(pedDTO);
		}

	// metodo para producto=================================================
	// metodo para producto=================================================
	// metodo para producto=================================================
	// metodo para producto=================================================
	@PostMapping("/crearProductos")
	public void crearProductos(@RequestBody List<ProductoDTO> dtoProductos) {
		productoMainService.crearProductos(dtoProductos);
	}

	@PostMapping("/crearProducto")
	public ProductoVM crearProducto(@Valid @RequestBody ProductoDTO dtoProducto) {
		// crear cliente para llamar al metodo del service que recibe JSON
		Producto producto = productoMainService.crearProducto(dtoProducto);
		return new ProductoVM(producto);
	}

	@GetMapping(path = { "/productos" })
	public List<ProductoVM> getAllProductos() {
		return productoMainService.mostrarProductos();
	}

	// metodo para producto
	@GetMapping(path = { "productos/{id}" })
	public ProductoVM getProductoPorId(@PathVariable long id) {
		return productoMainService.mostrarProductoPorId(id);
	}

	// metodo para producto
	@PutMapping("producto/{id}")
	public Producto actualizarProducto(@Valid @PathVariable long id, @RequestBody ProductoDTO productoDTO) {
		return productoMainService.modificarProducto(productoDTO);
	}

	// metodo para producto
	@PutMapping("productos/modificarMasivo")
	public void actualizarProductos(@Valid @RequestBody List<ProductoDTO> productoDTO) {
		productoMainService.modificarProductos(productoDTO);
	}

	// metodo para producto
	@DeleteMapping("producto/{id}")
	public void eliminarProducto(@PathVariable long id) {
		productoMainService.eliminarPorId(id);
	}
	// metodo para producto
		@DeleteMapping("productos/eliminarMasivo")
		public void eliminarProductos(@RequestBody List<ProductoDTO> prodDto) {
			productoMainService.eliminarPorIdMasivo(prodDto);
		}
	// ---=============------------------------------
	// ---=============------------------------------
	// ---=============------------------------------
	// ---=============------------------------------
	// ---=============------------------------------
	@PostMapping("/crearPedProd")
	public void crearPedProd(@RequestBody ProductoPedidoDTO dtoProdPed) {
		prodPedService.crearProdPed(dtoProdPed);
	}
	@GetMapping(path = { "/prodpeds" })
	public List<ProdPedVM> getAllProdPeds() {
		return prodPedService.mostrarProdPeds();
	}
	@PostMapping("/crearPedConDetalles")
	public void crearPedConDetalles(@RequestBody PedidoConDetallesDTO dtoPedConDetalles) {
		pedidoMainService.crearPedConDetalles(dtoPedConDetalles);
	}
	@GetMapping(path = { "/pedidoConDetalles" })
	public List<PedidoConDetallesVM> getAllPedidosConDetalles() {
		return pedidoMainService.mostrarPedidosConDetalles();
	}



	//metodos masivos cliente/pedido/producto
	@PutMapping("clientePed/{id}")
	public ClienteExtendedVM actualizarCliente(@Valid @PathVariable long id,
			@RequestBody ClientoPedidoPutDTO clientePedidoDTO) {
		Cliente clienteModificado = clienteMainService.modificarClienteConPedidos(id, clientePedidoDTO);
		return new ClienteExtendedVM(clienteModificado);

	}

	@PostMapping("/crearClientePedidos")
	public ClienteExtendedVM crearClienteConPedido(@Valid @RequestBody ClientePedidoDTO dtoClientePed) {
		// crear cliente para llamar al metodo del service que recibe JSON
		Cliente cliente = clienteMainService.crearClienteConPedidos(dtoClientePed);
		return new ClienteExtendedVM(cliente);

	}

	@PostMapping("/crearClientePedidosProductos")
	public ClienteExtendedVM crearClientePedidoProd(@Valid
			@RequestBody ClientePedidoProductoDTO dtoClientePedProd) {
		// crear cliente para llamar al metodo del service que recibe JSON
		Cliente cliente = clienteMainService.crearClienteConPedProd(dtoClientePedProd);
		return new ClienteExtendedVM(cliente);

	}

	@GetMapping(path = { "/clientesPedidos" })
	public List<ClienteExtendedVM> getAll() {
		return clienteMainService.mostrarClientesConPedidos();
	}

	@GetMapping(path = { "clientesPedidos/{id}" })
	public ClienteExtendedVM getCliPedPorId(@PathVariable long id) {
		return clienteMainService.mostrarUnClientePedidosPorId(id);
	}

	@GetMapping(path = { "/pedidoss" })
	public List<PedidoExtendedVm> getAllPed() {

		return pedidoMainService.mostrarPedidoss();

	}

	@GetMapping(path = { "/pedidoExt/{id}" })
	public PedidoExtendedVm getAllPedId(@PathVariable long id) {

		return pedidoMainService.mostrarPedidoPorId(id);
	}

// busqueda de usuarios por nombre
	@GetMapping("/cliente/nombre/{nombre}")
	public ClienteExtendedVM buscarClientePorNombre(@PathVariable String nombre) {
		return clienteMainService.buscarPorNombre(nombre);
	}

}
