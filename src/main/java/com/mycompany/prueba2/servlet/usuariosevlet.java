package com.mycompany.prueba2.servlet;

import com.mycompany.prueba2.dao.usuarioDAO;
import com.mycompany.prueba2.modelo.usuario;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/usuarioservlet")
public class usuariosevlet extends HttpServlet {

    usuarioDAO dao = new usuarioDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // ACTUALIZAR
        if ("actualizar".equals(action)) {

            usuario u = new usuario();

            u.setId(
                Integer.parseInt(
                    request.getParameter("id")
                )
            );

            u.setUsuario(
                request.getParameter("usuario")
            );

            u.setContraseña(
                request.getParameter("contraseña")
            );

            dao.actualizar(u);

            response.sendRedirect("usuarioservlet");
            return;
        }

        // GUARDAR
        String nombre =
                request.getParameter("usuario");

        String contraseña =
                request.getParameter("contraseña");

        usuario u = new usuario();

        u.setUsuario(nombre);
        u.setContraseña(contraseña);

        dao.guardar(u);

        response.sendRedirect("usuarioservlet");
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // ELIMINAR
        if ("eliminar".equals(action)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            dao.eliminar(id);

            response.sendRedirect("usuarioservlet");
            return;
        }

        // EDITAR
        if ("editar".equals(action)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            usuario u = dao.buscar(id);

            request.setAttribute("usuario", u);

            request.getRequestDispatcher("editar.jsp")
                    .forward(request, response);

            return;
        }

        // LISTAR
        List<usuario> lista = dao.listar();

        request.setAttribute("lista", lista);

        request.getRequestDispatcher("listar.jsp")
                .forward(request, response);
    }
}