package mr.univ.boutique.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mr.univ.boutique.application.OrderService;
import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.PaymentMethod;

import java.io.IOException;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Inject
    private OrderService orderService;

    @Inject
    private SessionCart sessionCart;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            PaymentMethod method = PaymentMethod.valueOf(
                    request.getParameter("paymentMethod")
            );

            String phone = request.getParameter("phone");

            Order order = orderService.placeOrder(
                    sessionCart.getCart(),
                    method,
                    phone
            );

            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<h1>Commande confirmée</h1>");
            response.getWriter().println("<p>Numéro : " + order.number() + "</p>");
            response.getWriter().println("<p>Montant : " + order.total() + "</p>");
            response.getWriter().println("<p>Paiement : " + order.paymentMethod() + "</p>");

        } catch (IllegalArgumentException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}