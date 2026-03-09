<%@page import="Modelo.Libro"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Formulario de Libro</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
        <%
            Libro libro = (Libro) request.getAttribute("libro");
            
            if (libro == null) {
                libro = new Libro();
                libro.setId(0);
                libro.setTitulo("");
                libro.setDescripcion("");
                libro.setUrlImagen("");
            }
        %>
        
        <div class="container mt-5">
            <div class="row justify-content-center">
                <div class="col-md-6">
                    <div class="card shadow">
                        <div class="card-header bg-primary text-white text-center">
                            <h4 class="mb-0"><%= (libro.getId() > 0) ? "Editar libro" : "Nuevo libro" %></h4>
                        </div>
                        <div class="card-body p-4">
                            <form action="LibroServlet" method="POST">
                                <input type="hidden" name="id" value="<%= libro.getId() %>">

                                <div class="mb-3">
                                    <label class="form-label fw-bold">Título</label>
                                    <input type="text" name="titulo" class="form-control" value="<%= libro.getTitulo() %>" required>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label fw-bold">Descripción</label>
                                    <textarea name="descripcion" class="form-control" rows="3" required><%= libro.getDescripcion() %></textarea>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label fw-bold">URL de la Imagen</label>
                                    <input type="text" name="urlImagen" class="form-control" value="<%= libro.getUrlImagen() %>" placeholder="https://..." required>
                                </div>

                                <div class="d-grid gap-2">
                                    <button type="submit" name="accion" value="<%= (libro.getId() > 0) ? "Actualizar" : "Guardar" %>" class="btn btn-success">
                                        <%= (libro.getId() > 0) ? "Actualizar cambios" : "Guardar registro" %>
                                    </button>
                                    <a href="LibroServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
