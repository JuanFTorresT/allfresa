package model;

import java.util.ArrayList;

public class DetallePedido {
	private int id;
	private static int idSiguiente = 1;
	private Producto producto;
	private Pedido pedido;
	private int cantidad;
	private double subtotal;
	
	public DetallePedido() {
		id = idSiguiente;

		idSiguiente++;
	}

	public DetallePedido(Producto producto, Pedido pedido, int cantidad, double subtotal) {
		id = idSiguiente;
		this.producto = producto;
		this.pedido = pedido;
		this.cantidad = cantidad;
		this.subtotal = subtotal;
		idSiguiente++;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public void setPedido(Pedido pedido) {
		this.pedido = pedido;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}
	
	
	
	
	
	
}
