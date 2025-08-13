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

        <h2 class="titulo">Editar un producto</h2>

        <div class="containerContenido">
            <form action="ActualizarProductoServlet" method="post" class="formulario">
            	<input type="hidden" name="id" value="${producto.id}">
                <label for="">Nombre:</label>
                <input type="text" name="nombre" id="nombre" value="${producto.nombre }">
                <label for="">Precio:</label>
                <input type="number" name="precio" id="precio" value="${producto.precio }">
                <label for="">Descripción:</label>
                <textarea rows="10" name="descripcion" id="descripcion">${producto.descripcion }</textarea>
                <div class="containerBotones">
	   	        	<c:url var="urlProductos" value="Productos.jsp"></c:url>
		            <button type="button" class="btn-ventana btn-secundario" onclick="location.href='${urlProductos}'">Ver Productos</button>
	                <input type="submit" class="btn-ventana btn-principal" value="Editar Producto"/>
	            </div>
            </form>


        </div>

    </div>
</body>
</html>