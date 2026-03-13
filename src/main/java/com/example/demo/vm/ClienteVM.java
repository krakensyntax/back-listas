package com.example.demo.vm;

import com.example.demo.entity.Cliente;

public class ClienteVM {
	
	private Long id;
	private String nombre;
	private String apellidos;
	
	public ClienteVM() {
		super();
	}
	public ClienteVM(Cliente cliente) {
		super();
		this.id = cliente.getId();
		this.nombre = cliente.getNombre();
		this.apellidos = cliente.getApellidos();
	}
	public ClienteVM(Long id, String nombre, String apellidos) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
	}


    public Long getId() {
		return id;
	}
	public String getNombre() {
		return nombre;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	
}
