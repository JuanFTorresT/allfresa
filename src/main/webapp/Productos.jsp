<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<% 
    // Si no hay datos en el request, redirige al servlet
    if (request.getAttribute("listaProductos") == null) {
        response.sendRedirect("CargarProductosServlet");
        return; // para que no siga cargando el resto del JSP
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <link rel="stylesheet" href="css/stylesProductos.css">
<title>Productos</title>
</head>
<body>
	<div class="container">

	    <h2 class="titulo">Productos</h2>
	
	    <div class="containerContenido">
	        <table>
	            <thead>
	                <tr>
	                    <th>PRODUCTO</th>
	                    <th>PRECIO</th>
	                    <th>DESCRIPCIÓN</th>
	                    <th>ACCIONES</th>
	                </tr>
	            </thead>
	            <tbody>
	            <c:forEach var="producto" items="${listaProductos}">
	                <tr>
	                    <td>${producto.nombre }</td>
	                    <td>${producto.precio }</td>
	                    <td>${producto.descripcion }</td>
	                    <td>
	                    	<c:url var="urlEditarProducto" value="EditarProducto.jsp"></c:url>
	                    	<button class="btn-fila btn-editar" onclick="location.href='EditarProductoServlet?id=${producto.id}'">Editar</button>
	                    	<c:url var="urlEliminarProducto" value="Producto.jsp"></c:url>
	                    	<button class="btn-fila btn-eliminar" onclick="location.href='EliminarProductoServlet?id=${producto.id}'">Eliminar</button>
                    	</td>
	                </tr>
				</c:forEach>
	            </tbody>
	        </table>
	
	        <div class="containerBotones">
	        	<c:url var="urlIndex" value="Index.jsp"></c:url>
	            <button class="btn-ventana btn-secundario" onclick="location.href='${urlIndex}'">Ir al menú principal</button>
	            <c:url var="urlCrearProducto" value="CrearProducto.jsp"></c:url>
	            <button class="btn-ventana btn-principal" onclick="location.href='${urlCrearProducto}'">Crear producto</button>
	        </div>
	    </div>
	</div>
</body>
</html>