package model;

public class Producto {
	private int id;
	private static int idSiguiente = 1;
	private String nombre;
	private double precio;
	private String descripcion;
	
	public Producto() {
		id += idSiguiente;
		idSiguiente++;
	}

	public Producto(String nombre, double precio, String descripcion) {
		id += idSiguiente;
		this.nombre=nombre;
		this.precio = precio;
		this.descripcion = descripcion;
		idSiguiente++;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
