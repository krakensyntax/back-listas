package com.example.demo.repository;

import com.example.demo.entity.Cliente;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;





public interface ClienteRepository extends CrudRepository<Cliente, Long> {

    Optional<Cliente> findByNombreIgnoreCase(String nombre);


    Optional<Cliente> findByApellidosIgnoreCase(String apellido);

}

