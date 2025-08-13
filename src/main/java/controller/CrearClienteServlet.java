package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProductoDAO;
import model.Cliente;
import model.DetallePedido;
import model.Pedido;
import model.Producto;

/**
 * Servlet implementation class CrearClienteServlet
 */
@WebServlet("/CrearClienteServlet")
public class CrearClienteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CrearClienteServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		//SE CREA LA LISTA DE DETALLES DEL PEDIDO
		//LA LISTA DE DETALLES DEBERÍA INCLUIR A QUE ID PEDIDO PERTENECE CADA DETALLE.
		ArrayList<DetallePedido> detallesPedido = new ArrayList<DetallePedido>();
		
		//SE ESTABLECE CUAL ES EL PRODUCTO QUE ESTÁN AGREGANDO A LA LISTA DE PRODUCTOS.
		int producto = Integer.parseInt(request.getParameter("productoSeleccionado"));
		ProductoDAO daoProducto = new ProductoDAO();
		Producto productoSeleccionado = daoProducto.obtenerProductoPorId(producto);
		
		//SE AGREGA EL PEDIDO A LA LISTA DE DETALLES PERO AQUÍ SE DEBE MANEJAR SESION PARA AGREGARLOS 1 A 1 Y QUE SE MANTENGA LA LISTA
		DetallePedido detalle = new DetallePedido();
		
		
		//SE ESTABLECEN LOS PARAMETROS DEL CLIENTE PARA CREAR EL OBJETO QUE SE ENVIARÁ AL DAO PARA GENERAR EL INSERT DEL CLIENTE
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String celular = request.getParameter("celular");
		String direccion = request.getParameter("direccion");
		String barrio = request.getParameter("barrio");
		
		//Cliente cliente = new Cliente(cedula, nombre, apellido, celular, direccion, barrio, pedidos);
		
		System.out.println(producto);
	}

}
