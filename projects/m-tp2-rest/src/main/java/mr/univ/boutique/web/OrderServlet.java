package mr.univ.boutique.web;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mr.univ.boutique.application.OrderService;
import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.PaymentMethod;

import java.io.IOException;
import java.io.PrintWriter;

/** http://localhost:8080/boutique-api/order */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    @Inject
    OrderService orderService;

    @Inject
    SessionCart cart;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        PrintWriter out = page(resp, "Commander");
        out.printf("<p>Total TTC : <strong>%s MRU</strong></p>%n", cart.cart().total());
        out.println("<form method='post'><p>Moyen de paiement : <select name='method'>");
        for (PaymentMethod m : PaymentMethod.values()) {
            out.printf("<option>%s</option>%n", m);
        }
        out.println("</select></p><p>Téléphone : <input name='phone' required pattern='[234][0-9]{7}'></p>");
        out.println("<button>Payer</button></form><p><a href='catalog'>Retour au catalogue</a></p></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        PaymentMethod method = PaymentMethod.valueOf(req.getParameter("method"));
        String phone = req.getParameter("phone");
        PrintWriter out = page(resp, "Commande");
        try {
            Order order = orderService.place(cart.cart(), method, phone);
            cart.clear();
            out.printf("<p>Commande <strong>%s</strong> confirmée : %s MRU payés par %s (réf. %s).</p>%n",
                    order.number(), order.total(), order.paymentMethod(), order.paymentReference());
        } catch (IllegalStateException e) {
            out.printf("<p style='color:red'>%s</p>%n", e.getMessage());
        }
        out.println("<p><a href='catalog'>Retour au catalogue</a></p></body></html>");
    }

    private PrintWriter page(HttpServletResponse resp, String title) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.printf("<!DOCTYPE html><html lang='fr'><head><meta charset='UTF-8'><title>%s</title></head><body>"
                + "<h1>Boutique Sahel — %s</h1>%n", title, title);
        return out;
    }
}
