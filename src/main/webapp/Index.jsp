<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="css/stylesIndex.css">
<title>Menú Principal</title>
</head>
<body>
    <div class="container">
       <div class="panelIzquierdo">
           <img src="img/logo.png" alt="logo allfresa" >
           <p class="nombreEmpresa">AllFresa</p>
       </div>
       <div class="panelDerecho">
           <p class="titulo">¿Qué quieres hacer?</p>
           <c:url var="urlCrearPedido" value="CrearPedido.jsp"></c:url>
           <button class="botonMenu" onclick="location.href='${urlCrearPedido}'" >Crear Pedido</button>
           <c:url var="urlProductos" value="Productos.jsp"></c:url>
           <button class="botonMenu" onclick="location.href='${urlProductos}'">Ver Productos</button>
           <button class="botonMenu">Ver Pedidos</button>
       </div>
    </div>
</body>
</html>