package com.atividade.controller;

import com.atividade.dao.VendedorDAO;
import com.atividade.model.Vendedor;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

/**
 * Entidade que representa um Vendedor no sistema
 * 
 * @author Miguel Sanz
 * @version 1.0
 */

@WebServlet("/vendedor")
public class VendedorController extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        VendedorDAO dao = new VendedorDAO();
        try {
            List<Vendedor> vendedores = dao.listarTodos();
            request.setAttribute("vendedores", vendedores);
            RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
            dispatcher.forward(request, response);
        } finally {
            dao.close();
        }
    }
}