package com.example.demo.dto;

//para crear cliente tal cual
public class ClienteDTO {
		
		//private long id;
		private String nombre;
		private String apellidos;

    public ClienteDTO(String nombre, String apellidos) {
		this.nombre = nombre;
		this.apellidos = apellidos;
    }


    //		public long getId() {
//			return id;
//		}
//		public void setId(long id) {
//			this.id = id;
//		}
//		
		public String getNombre() {
			return nombre;
		}
		public String getApellidos() {
			return apellidos;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public void setApellidos(String apellidos) {
			this.apellidos = apellidos;
		}
}
