package mr.univ.boutique.web;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mr.univ.boutique.application.Catalog;
import mr.univ.boutique.domain.Product;

import java.io.IOException;
import java.io.PrintWriter;

/** http://localhost:8080/boutique-api/catalog */
@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    @Inject
    Catalog catalog;            // une seule instance pour toute l'application

    @Inject
    SessionCart cart;           // en réalité un proxy : le bon panier pour chaque utilisateur

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang='fr'><head><meta charset='UTF-8'><title>Catalogue</title></head><body>");
        out.println("<h1>Boutique Sahel — Catalogue</h1>");
        out.println("<table border='1' cellpadding='4'><tr><th>Produit</th><th>Prix (MRU)</th><th></th></tr>");
        for (Product p : catalog.findAll()) {
            out.printf("<tr><td>%s</td><td>%s</td><td><form method='post'>"
                    + "<input type='hidden' name='id' value='%d'>"
                    + "<input type='number' name='quantity' value='1' min='1' style='width:4em'> "
                    + "<button>Ajouter</button></form></td></tr>%n", p.name(), p.price(), p.id());
        }
        out.println("</table>");
        out.printf("<p>Panier : %d article(s) — total TTC : <strong>%s MRU</strong></p>%n",
                cart.cart().itemCount(), cart.cart().total());
        out.printf("<p><small>Classe de l'objet injecté : %s</small></p>%n", cart.getClass().getName());
        out.println("<p><a href='order'>Commander</a></p></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        long id = Long.parseLong(req.getParameter("id"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        catalog.findById(id).ifPresent(p -> cart.add(p, quantity));
        resp.sendRedirect("catalog");   // Post-Redirect-Get : pas de double ajout si on actualise la page
    }
}
