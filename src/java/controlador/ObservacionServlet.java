package controlador;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ObservacionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String grado = request.getParameter("grado");
        String acudiente = request.getParameter("acudiente");
        String telefono = request.getParameter("telefono");
        String periodo = request.getParameter("periodo");
        String tipo = request.getParameter("tipo");
        String descripcion = request.getParameter("descripcion");

        request.setAttribute("nombre", nombre);
        request.setAttribute("grado", grado);
        request.setAttribute("periodo", periodo);
        request.setAttribute("tipo", tipo);
        request.setAttribute("descripcion", descripcion);

        RequestDispatcher rd = request.getRequestDispatcher("resultado.jsp");
        rd.forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.getWriter().println("Módulo HojaEduca en ejecución");
    }
}