package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	private final String URL ="jdbc:mysql://localhost:3306/proyectoallfresa";
	private final String USER ="root";
	private final String PASSWORD ="";
	
	public Connection getConnection() {
		Connection miConexion = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			miConexion = DriverManager.getConnection(URL, USER,PASSWORD);
        	System.out.println("Conectado a la base de datos");
        	
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error en la conexion a la base de datos");
		}
		return miConexion;
	}

}
