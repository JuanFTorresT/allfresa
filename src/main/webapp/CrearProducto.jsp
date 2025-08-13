<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="css/styleCrearProducto.css">
<title>Crear un producto</title>
</head>
<body>
	<div class="container">

        <h2 class="titulo">Crear un producto</h2>

        <div class="containerContenido">
        
            <form name="formularioCrearProducto" action="InsertarProductoServlet" method="post" class="formulario">
            
                <label for="">Nombre:</label>
                <input type="text" name="nombre" id="">
                <label for="">Precio:</label>
                <input type="number" name="precio" id="">
                <label for="">Descripción:</label>
                <textarea rows="10"  name="descripcion"></textarea>
                
	            <div class="containerBotones">
	   	        	<c:url var="urlProductos" value="Productos.jsp"></c:url>
		            <button type="button" class="btn-ventana btn-secundario" onclick="location.href='${urlProductos}'">Ver Productos</button>
	                <input type="submit" class="btn-ventana btn-principal" value="Crear Producto"/>
	            </div>
	            
            </form>


        </div>

    </div>

</body>
</html>