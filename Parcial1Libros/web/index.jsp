<%@page import="java.util.List"%>
<%@page import="Modelo.Libro"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Catálogo de Libros</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="fw-bold">Libros Disponibles</h2>
            <a href="LibroServlet?accion=nuevo" class="btn btn-success">Agregar libro</a>
        </div>

        <hr>

        <div class="row">
            <%
                List<Libro> lista = (List<Libro>) request.getAttribute("libros");
                
                if (lista == null || lista.isEmpty()) {
            %>
                <div class="col-12 text-center py-5">
                    <div class="alert alert-warning border-0 shadow-sm">
                        <h5>No hay registros</h5>
                        <p>No hay libros</p>
                    </div>
                </div>
            <%
                } else {
                    for (Libro l : lista) {
            %>
                <div class="col-md-4 mb-4">
                    <div class="card h-100 shadow border-0">
                        <img src="<%= l.getUrlImagen() %>" class="card-img-top" style="height: 250px; object-fit: cover;" alt="Portada">
                        <div class="card-body text-center">
                            <h5 class="card-title fw-bold"><%= l.getTitulo() %></h5>
                            <p class="card-text text-muted"><%= l.getDescripcion() %></p>
                        </div>
                        <div class="card-footer bg-white border-0 pb-3 d-flex justify-content-around">
                            <a href="LibroServlet?accion=editar&id=<%= l.getId() %>" class="btn btn-outline-primary btn-sm px-4">Editar</a>
                            <a href="LibroServlet?accion=eliminar&id=<%= l.getId() %>" class="btn btn-outline-danger btn-sm px-4" onclick="return confirm('Confirmar')">Eliminar</a>
                        </div>
                    </div>
                </div>
            <% 
                    } 
                } 
            %>
        </div>
    </div>
</body>
</html>