
package controlador;
import dao.LibroDao;
import Modelo.Libro;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author davmo
 */
@WebServlet(name = "LibroServlet", urlPatterns = {"/LibroServlet"})
public class LibroServlet extends HttpServlet {
LibroDao dao= new LibroDao();
@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        if (accion == null || accion.equals("listar")) {
            request.setAttribute("libros", dao.listar());
            request.getRequestDispatcher("/index.jsp").forward(request, response);

        } else if (accion.equals("nuevo")) {
            request.setAttribute("libro", new Libro());
            request.getRequestDispatcher("/Formulario.jsp").forward(request, response);

        } else if (accion.equals("editar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Libro l = dao.listarId(id);
            request.setAttribute("libro", l);
            request.getRequestDispatcher("/Formulario.jsp").forward(request, response);

        } else if (accion.equals("eliminar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("LibroServlet?accion=listar");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String url = request.getParameter("urlImagen");

        Libro l = new Libro();
        l.setTitulo(titulo);
        l.setDescripcion(descripcion);
        l.setUrlImagen(url);

        if (accion.equals("Guardar")) {
            dao.agregar(l);
        } else if (accion.equals("Actualizar")) {
    String idS = request.getParameter("id");
    if (idS != null && !idS.isEmpty()) {
        int id = Integer.parseInt(idS);
        l.setId(id);
        dao.actualizar(l);
    }
}

        response.sendRedirect("LibroServlet?accion=listar");
    }//R........
 }    