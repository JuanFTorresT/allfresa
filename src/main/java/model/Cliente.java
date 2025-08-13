package model;

import java.util.ArrayList;

public class Cliente {

	private ArrayList<Pedido> pedidos;
	private int id;
	private static int idSiguiente = 1;
	private String cedula;
	private String nombre;
	private String apellido;
	private String celular;
	private String direccion;
	private String barrio;
	
	
	public Cliente() {
		id = idSiguiente;
		pedidos = new ArrayList<Pedido>();
		idSiguiente++;
	}


	public Cliente(String cedula, String nombre, String apellido, String celular, String direccion, String barrio, ArrayList<Pedido> pedidos) {
		id = idSiguiente;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
		this.celular = celular;
		this.direccion = direccion;
		this.barrio = barrio;
		this.pedidos = pedidos;
		idSiguiente++;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getCedula() {
		return cedula;
	}


	public void setCedula(String cedula) {
		this.cedula = cedula;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellido() {
		return apellido;
	}


	public void setApellido(String apellido) {
		this.apellido = apellido;
	}


	public String getCelular() {
		return celular;
	}


	public void setCelular(String celular) {
		this.celular = celular;
	}


	public String getDireccion() {
		return direccion;
	}


	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}


	public String getBarrio() {
		return barrio;
	}


	public void setBarrio(String barrio) {
		this.barrio = barrio;
	}
	
	
	
	
}
