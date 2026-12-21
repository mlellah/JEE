package mr.univ.boutique.web.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import mr.univ.boutique.application.Catalog;
import mr.univ.boutique.application.OrderService;
import jakarta.ws.rs.core.Response;
import java.net.URI;

import mr.univ.boutique.domain.Cart;
import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.Product;
import jakarta.validation.Valid;

import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class OrderResource {
    @Inject
    Catalog catalog;
    @Inject
    OrderService orderService;

    @POST
    public Response place(@Valid NewOrderDto dto) {
        Cart cart = new Cart();
        for (NewOrderDto.Line line : dto.lines) {
            Product product = catalog.findById(line.productId).orElseThrow(() -> new NotFoundException("Produit " + line.productId + " introuvable"));
            cart.add(product, line.quantity);
        }
        Order order = orderService.place(cart, dto.paymentMethod, dto.phone);
        return Response.status(Response.Status.CREATED).entity(OrderDto.from(order)).build();
    }
}
