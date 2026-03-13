package com.example.demo.service;

import com.example.demo.dto.ProductoPedidoDTO;
import com.example.demo.entity.Pedido;
import com.example.demo.entity.Producto;
import com.example.demo.entity.ProductoPedido;
import com.example.demo.entity.ProductoPedidoId;
import com.example.demo.repository.PedidoRepository;
import com.example.demo.repository.ProdPedRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.vm.ProdPedVM;
import com.example.demo.vm.ProductoVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdPedService {

    @Autowired
    private ProdPedRepository prodPedRepository;
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public void crearProdPed(ProductoPedidoDTO productoPedidoDTO) {
        ProductoPedido productoPedido = new ProductoPedido();
        Pedido pedido = pedidoRepository.findById(productoPedidoDTO.getId_pedido()).orElseThrow(() -> new IllegalArgumentException("No existe"));
        Producto producto = productoRepository.findById(productoPedidoDTO.getId_producto()).orElseThrow(() -> new IllegalArgumentException("No existe"));
        ProductoPedidoId productoPedido1 = new ProductoPedidoId(productoPedidoDTO.getId_pedido(),productoPedidoDTO.getId_producto());
        productoPedido.setId(productoPedido1);
        productoPedido.setPedido(pedido);
        productoPedido.setProducto(producto);
        productoPedido.setCantidad(productoPedidoDTO.getCantidad());
        productoPedido.setPrecio_unitario(productoPedidoDTO.getPrecio_unitario());

        prodPedRepository.save(productoPedido);
    }

    public List<ProdPedVM> mostrarProdPeds() {
        ArrayList<ProductoPedido> productosPedidos = (ArrayList<ProductoPedido>) prodPedRepository.findAll();
        ArrayList<ProdPedVM> productosPedidosVM = new ArrayList<ProdPedVM>();
        for (ProductoPedido productoPedido : productosPedidos) {
            ProdPedVM prodVm = new ProdPedVM(productoPedido);
            productosPedidosVM.add(prodVm);
        }
        return productosPedidosVM;

    }
}
