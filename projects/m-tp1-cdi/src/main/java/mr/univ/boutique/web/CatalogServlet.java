package mr.univ.boutique.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mr.univ.boutique.application.Catalog;

import java.io.IOException;

@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Inject
    private Catalog catalog;

    @Inject
    private SessionCart cart;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("products", catalog.findAll());
        request.setAttribute("cart", cart.getCart());

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h1>Boutique Sahel</h1>");
        response.getWriter().println("<p>Nombre de produits : "
                + catalog.findAll().size() + "</p>");
    }
}