package model;

import java.util.ArrayList;
import java.util.Date;

public class Pedido {
	private int id;
	private static int idSiguiente = 1;
	private double total;
	private Date fecha;
	private Cliente cliente;
	private ArrayList<DetallePedido> detallesPedido;
	
	public Pedido() {
		id= idSiguiente;

		idSiguiente++;
	}

	public Pedido(double total, Date fecha, Cliente cliente, ArrayList<DetallePedido> detallesPedido) {
		id= idSiguiente;
		this.total = total;
		this.fecha = fecha;
		this.cliente = cliente;
		this.detallesPedido = detallesPedido;
		idSiguiente++;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public ArrayList<DetallePedido> getDetallesPedido() {
		return detallesPedido;
	}

	public void setDetallesPedido(ArrayList<DetallePedido> detallesPedido) {
		this.detallesPedido = detallesPedido;
	}
	
	
	
	
	
	
}
