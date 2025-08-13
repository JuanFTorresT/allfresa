package dao;

import java.sql.Connection;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Producto;
import utils.DBConnection;

public class CargarProductosDAO {
	public List<Producto> cargarProductos() {
		List<Producto> lista = new ArrayList<Producto>();
		try {
			
			Connection miConexion = new DBConnection().getConnection();
        	Statement st = miConexion.createStatement();
        	ResultSet rs = st.executeQuery("SELECT * FROM PRODUCTO");
        	
        	while (rs.next()) {
				
        		Producto p = new Producto();
        		p.setId(rs.getInt(1));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setDescripcion(rs.getString("descripcion"));
                lista.add(p);
				
			}
        	
        	System.out.println("registro agregado");
        	
        	
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		
		return lista;
	}
}
