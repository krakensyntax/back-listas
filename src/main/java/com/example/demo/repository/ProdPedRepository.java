package com.example.demo.repository;

import com.example.demo.entity.ProductoPedido;
import com.example.demo.entity.ProductoPedidoId;
import org.springframework.data.repository.CrudRepository;

public interface ProdPedRepository extends CrudRepository<ProductoPedido, ProductoPedidoId> {
}
