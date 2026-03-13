
package com.example.demo.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.PedidoRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.ProdPedRepository;
import com.example.demo.vm.ClienteExtendedVM;
import com.example.demo.vm.ClienteVM;

import jakarta.validation.Valid;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository cliRepo;

    @Autowired
    private PedidoRepository pedRepo;

    @Autowired
    private ProductoRepository prodRepo;

    @Autowired
    private ProdPedRepository prodPedRepo;

    /*----------------crear----------------*/
    public List<Cliente> crearClientes(@Valid List<ClienteDTO> dtoClientes) {

        List<Cliente> clientes = dtoClientes
                .stream()
                .map(dto -> new Cliente(dto.getNombre(), dto.getApellidos()))
                .toList();
        return (List<Cliente>) cliRepo.saveAll(clientes);
    }
    public Cliente crearCliente(ClienteDTO dto) {

        return cliRepo.save(new Cliente(dto.getNombre(), dto.getApellidos()));
    }

    public Cliente crearClienteConPedidos(ClientePedidoDTO dtoClientePedido) {

        // 1. Crear cliente sin pedidos
        Cliente cliente = crearCliente(new ClienteDTO(dtoClientePedido.getNombre(), dtoClientePedido.getApellidos()));

        // 2. Cargar pedidos reales
        List<Long> ids = dtoClientePedido.getPedidos()
                .stream()
                .map(PedidoDTOPut::getId_pedido)
                .toList();
        // 3. Cargar todos los pedidos en una sola consulta
        List<Pedido> pedidos = (List<Pedido>) pedRepo.findAllById(ids);
        // Validar que existen todos los pedidos
             if (pedidos.size() != ids.size()) {
                throw new IllegalArgumentException("Uno o más pedidos no existen"); }
        // 4. Asignar cliente a cada pedido
        pedidos.forEach(pedido -> pedido.setCliente(cliente));
        // 4. Guardar pedidos actualizados
        pedRepo.saveAll(pedidos);
        // 5. Asignar pedidos al cliente
        cliente.setPedidos(pedidos);

        return cliente;
    }
    public Pedido crearPedido(PedidoConDetallesDTO dtoPedido,Cliente cliente) {

        return pedRepo.save(new Pedido(dtoPedido.getNom_pedido(),dtoPedido.getNum_pedido(),cliente));
    }
    public ProductoPedido crearProductoPedido(ProductoPedidoDTO dtoProductoPedido,Pedido pedido) {

        Producto producto = prodRepo.findById(dtoProductoPedido.getId_producto())
                .orElseThrow(() -> new IllegalArgumentException("No existe el producto "+dtoProductoPedido.getId_producto()));
        ProductoPedidoId idComp = new ProductoPedidoId(dtoProductoPedido.getId_producto(),dtoProductoPedido.getId_pedido());
        ProductoPedido pP = new ProductoPedido(idComp,pedido,producto,dtoProductoPedido.getCantidad(),dtoProductoPedido.getPrecio_unitario());
        pedido.getDetalles().add(pP);
        producto.getDetalles().add(pP);

        return prodPedRepo.save(pP);

    }

    public Cliente crearClienteConPedProd(ClientePedidoProductoDTO dtoClientePedidoProd) {

        // 1. Crear cliente sin pedidos
        ClienteDTO cliVM = new ClienteDTO(dtoClientePedidoProd.getNombre(),dtoClientePedidoProd.getApellidos());
        Cliente cliente = crearCliente(cliVM);
        List<Pedido> pedidos = dtoClientePedidoProd.getPedidos()
                .stream()
                .map(pedidoConDetallesDTO -> {
            Pedido pedido = crearPedido(pedidoConDetallesDTO, cliente);
            pedidoConDetallesDTO.getProdPedDTO()
                    .forEach(prodPedidoConDetallesDTO -> crearProductoPedido(prodPedidoConDetallesDTO, pedido));
            return pedido;
        }).toList();
//        for (PedidoConDetallesDTO pedidoDto : dtoClientePedidoProd.getPedidos()) {
//            Pedido pedido = crearPedido(pedidoDto,cliente);
//            for (ProductoPedidoDTO productoPedDto : pedidoDto.getProdPedDTO()) {
//                crearProductoPedido(productoPedDto,pedido);
// // }
        // . guardar productosPedidos
        pedRepo.saveAll(pedidos);
        // Asignar pedidos al cliente
        cliente.setPedidos(pedidos);
        return cliente;
    }



/*-----------------LEER-------------------*/
    public ClienteVM mostrarClientePorId(Long id) {

        return new ClienteVM(buscarPorId(id));
    }

    public Cliente buscarPorId(long id) {
        return cliRepo.findById(id).orElseThrow(() -> new RuntimeException("elor") );
    }

    public ClienteExtendedVM mostrarUnClientePedidosPorId(long id) {
            return  new ClienteExtendedVM(buscarPorId(id));
    }

    public List<ClienteExtendedVM> mostrarClientesConPedidos() {
        return  ((ArrayList<Cliente>) cliRepo.findAll())
                .stream()
                .map(ClienteExtendedVM::new)
                .toList();
    }
    public ClienteExtendedVM buscarPorNombre(String nombre) {
        Cliente clientePorNombre = cliRepo.findByNombreIgnoreCase(nombre)
                .orElseThrow(() -> new IllegalArgumentException("Nombre no esta"));
        return new ClienteExtendedVM(clientePorNombre);
    }
    public List<ClienteVM> mostrarClientes() {

        return ((List<Cliente>) cliRepo.findAll()).stream().map(ClienteVM::new).toList();
    }

    public List<Cliente> modificarClientes(List<ClienteDTOPut> dtoPutClientes) {

        //3.Convertir la lista a un mapa para acceso rapido
        Map<Long,Cliente> mapa = ((List<Cliente>) cliRepo.findAllById(dtoPutClientes
                .stream().map(ClienteDTOPut::getId).toList()))
                .stream().collect(Collectors.toMap(Cliente::getId, c -> c));

        dtoPutClientes.forEach(dto -> {
            Cliente cliente = mapa.get(dto.getId());
            if (cliente != null) {
                throw new RuntimeException("Cliente no encontrado" + dto.getId());
            }
            cliente.setNombre(dto.getNombre());
            cliente.setApellidos(dto.getApellidos());
        });
        return (List<Cliente>) cliRepo.saveAll(mapa.values());
//        //4.Recorrer los DTOs y actualizar
//        for (ClienteDTOPut clienteDto : dtoPutClientes) {
//            Cliente cliente = mapa.get(clienteDto.getId());
//            if (cliente==null) {
//                throw new RuntimeException("Producto no encontrado "+clienteDto.getId());
////				Cliente cliente2 = mapa.get(clienteDto.getId());
////					cliente2 = new Cliente();
////					cliente2.setId(clienteDto.getId());
//            }
//            cliente.setNombre(clienteDto.getNombre());
//            cliente.setApellidos(clienteDto.getApellidos());
//            cliente.setPedidos(null);
//            clientesActualizados.add(cliente);
//        }
//        //5.guardar todos
//        return (List<Cliente>) cliRepo.saveAll(clientesActualizados);
    }
    public Cliente modificarCliente(long id, ClienteDTOPut dtoCliente) {
        Cliente cliente = buscarPorId(id);
        cliente.setNombre(dtoCliente.getNombre());
        cliente.setApellidos(dtoCliente.getApellidos());
        return cliRepo.save(cliente);
    }


    public Cliente modificarClienteConPedidos(long id, ClientoPedidoPutDTO dtoClientePedido) {
        Cliente clienteExistente = buscarPorId(id);
        // actualizar
        clienteExistente.setNombre(dtoClientePedido.getNombre());
        clienteExistente.setApellidos(dtoClientePedido.getApellidos());

        List<Pedido> pedidos = dtoClientePedido.getPedidos().stream()
                .map(p -> pedRepo.findById(p.getId_pedido())
                        .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado" + p.getId_pedido())))
                .peek(p -> p.setCliente(clienteExistente)).toList();


        // 4. Guardar pedidos actualizados
        pedRepo.saveAll(pedidos);

        // 5. Asignar pedidos al cliente
        clienteExistente.setPedidos(pedidos);

        return clienteExistente;

    }

/*------------------eliminar----------------------*/

    public boolean existeCliente(long id) {
        boolean cliente = cliRepo.existsById(id);
        if (cliente) {
            return true;
        }
        return false;

    }

    public void eliminarPorId(long id) {

        cliRepo.deleteById(id);

    }
    public void eliminarPorIdMasivo(List<ClienteDTOPut> clientesDto) {

        cliRepo.deleteAllById(clientesDto.stream().map(ClienteDTOPut::getId).toList());

    }

}

