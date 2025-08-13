<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<% 
    // Si no hay datos en el request, redirige al servlet
    if (request.getAttribute("listaProductos") == null) {
        response.sendRedirect("CargarProductosPedidoServlet");
        return; // para que no siga cargando el resto del JSP
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="css/styleCrearPedido.css">
<title>Crear Pedido</title>
</head>
<body>
	<div class="container">

        <h2 class="titulo">Crear un pedido</h2>

        <div class="containerContenido">
            <form action="CrearClienteServlet" method="post" class="formulario">
                <div class="panelIzquierdo">
                    <h2 class="titulo">Datos del cliente</h2>
                    <label for="">Cedula:</label>
                    <input type="text" name="" id="">
                    <label for="">Nombre:</label>
                    <input type="text" name="" id="">
                    <label for="">Apellido:</label>
                    <input type="text" name="" id="">
                    <label for="">Celular:</label>
                    <input type="text" name="" id="">
                    <label for="">Dirección:</label>
                    <input type="text" name="" id="">
                    <label for="">Barrio:</label>
                    <input type="text" name="" id="">
                </div>
                <div class="panelDerecho">
                    <h2 class="titulo">Datos del pedido</h2>
                    <label for="">Producto:</label>
                    
                    <!-- Aquí está el select de los productos -->
                    
                    <select name="productoSeleccionado" id="">
                    <c:forEach var="producto" items="${listaProductos}">
                        <option value="${producto.id}">${producto.nombre}&ensp;- $${producto.precio }</option>
					</c:forEach>

                    </select>
                    <label for="">Cantidad:</label>
                    <div class="selectorCantidad">
                        <button type="button" class="btn-cantidad">-</button>
                        <input type="number" name="" id="inputCantidad" readonly value="1">
                        <button type="button" class="btn-cantidad">+</button>
                    </div>
                    
                    <button type="button" class="btn-ventana btn-principal btn-agregarProducto" >Agregar Producto</button>
                    <label for="">Resumen del pedido:</label>
                    <div class="tablaScroll">
                        <table>
                            <thead>
                                <tr>
                                    <th>PRODUCTO</th>
                                    <th>CANTIDAD</th>
                                    <th>SUBTOTAL</th>
                                    <th>ACCION</th>                  
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>AllPeach</td>
                                    <td>1</td>
                                    <td>$14.000</td>
                                    <td><button class="btn-fila btn-eliminar" type="button">Eliminar</button></td>
                                    
                                </tr>
                                <tr>
                                    <td>AllChocolatosa</td>
                                    <td>1</td>
                                    <td>$14.000</td>
                                    <td><button class="btn-fila btn-eliminar" type="button">Eliminar</button></td>
                                    
                                </tr>
                                <tr>
                                    <td>Salsa de arequipe</td>
                                    <td>1</td>
                                    <td>$0</td>
                                    <td><button class="btn-fila btn-eliminar" type="button">Eliminar</button></td>
                                    
                                </tr>
                                <tr>
                                    <td>Salsa de arequipe</td>
                                    <td>1</td>
                                    <td>$0</td>
                                    <td><button class="btn-fila btn-eliminar" type="button">Eliminar</button></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                    <label for="">Nota:</label>
                    <textarea rows="5" ></textarea>
                </div>
                
                            <div class="containerBotones">
                <c:url var="urlIndex" value="Index.jsp"></c:url>
	            <button class="btn-ventana btn-secundario" onclick="location.href='${urlIndex}'">Ir al menú principal</button>
                <input type="submit" class="btn-ventana btn-principal" value="Crear Pedido"/>
            </div>
                
            </form>


        </div>

    </div>
</body>
</html>