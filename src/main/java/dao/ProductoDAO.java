package dao;

import java.sql.*;

import model.Producto;
import utils.DBConnection;

public class ProductoDAO {
	
	public boolean insertarProducto(Producto producto) {
		String consultaSql = "INSERT INTO PRODUCTO (`nombre`, `precio`, `descripcion`) VALUES (?,?,?)";
		try {
			
			Connection miConexion = new DBConnection().getConnection();
        	PreparedStatement pst = miConexion.prepareStatement(consultaSql);
        	pst.setString(1, producto.getNombre());
        	pst.setDouble(2, producto.getPrecio());
        	pst.setString(3, producto.getDescripcion());
        	
        	System.out.println("registro agregado");
        	
        	return pst.executeUpdate()>0;
        	
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public Producto obtenerProductoPorId(int id) {
		String consultaSql = "SELECT * FROM PRODUCTO WHERE id=?";
		Producto producto = null;
		try {
			
			Connection miConexion = new DBConnection().getConnection();
        	PreparedStatement pst = miConexion.prepareStatement(consultaSql);
        	pst.setInt(1, id);
        	ResultSet rs = pst.executeQuery();
        	
        	while (rs.next()) {
				producto = new Producto();
				producto.setId(rs.getInt(1));
				producto.setNombre(rs.getString(2));
				producto.setPrecio(rs.getDouble(3));
				producto.setDescripcion(rs.getString(4));
			}
        	
        	
        	
		} catch (Exception e) {
			e.printStackTrace();

		}
		
		return producto;
	}
	
	public boolean actualizarProducto(Producto producto, int id) {
		String consultaSql = "UPDATE PRODUCTO SET nombre=?, precio=?, descripcion=? WHERE id=?";
		try {
			
			Connection miConexion = new DBConnection().getConnection();
        	PreparedStatement pst = miConexion.prepareStatement(consultaSql);
        	pst.setString(1, producto.getNombre());
        	pst.setDouble(2, producto.getPrecio());
        	pst.setString(3, producto.getDescripcion());
            pst.setInt(4, id); // <- aquí pasamos el id
            
            System.out.println(producto.getNombre());
            System.out.println(producto.getPrecio());
            System.out.println(producto.getDescripcion());

        	
            System.out.println("Producto actualizado: " + producto.getNombre());
        	
        	return pst.executeUpdate()>0;
        	
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean eliminarProductoPorId(int id) {
		String consultaSql = "DELETE FROM PRODUCTO WHERE id=?";
		
		try {
			
			Connection miConexion = new DBConnection().getConnection();
        	PreparedStatement pst = miConexion.prepareStatement(consultaSql);
            pst.setInt(1, id); // <- aquí pasamos el id

        	
            System.out.println("Producto actualizado: ");
        	
        	return pst.executeUpdate()>0;
        	
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
}
