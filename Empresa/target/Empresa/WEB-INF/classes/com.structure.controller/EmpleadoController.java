package resources.com.structure.controller;
import resources.com.structure.dao.EmpleadoDAO;
import resources.com.structure.model.Empleado;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



/**
 * Servlet implementation class EmpleadoController
 */
@WebServlet(description = "administra peticiones de empleados de una empresa", urlPatterns = { "/empleados" })
public class EmpleadoController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public EmpleadoController() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */

protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    // TODO Auto-generated method stub

    String opcion = request.getParameter("opcion");

    if (opcion.equals("listar")) {

        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        List<Empleado> lista = new ArrayList<>();
        try {
            lista = empleadoDAO.obtenerEmpleados();
            for (Empleado emple : lista) {
                System.out.println(emple);
            }

            request.setAttribute("lista", lista);
            RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/listar.jsp");
            requestDispatcher.forward(request, response);

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        System.out.println("Usted a presionado la opcion listar");
    }
}

}

