package mr.univ.boutique.web.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import mr.univ.boutique.application.Catalog;
import mr.univ.boutique.domain.Product;

import java.net.URI;
import java.util.List;

/** http://localhost:8080/boutique-api/api/products */
@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class ProductResource {

    @Inject
    Catalog catalog;

    /** GET /api/products?page=0&size=20 (pagination ajoutée en séance 8) */
    @GET
    public List<ProductDto> list(@QueryParam("page") @DefaultValue("0") @Min(0) int page,
                                 @QueryParam("size") @DefaultValue("20") @Min(1) @Max(100) int size) {
        return catalog.findAll().stream()
                .skip((long) page * size)
                .limit(size)
                .map(ProductDto::from)
                .toList();
    }

    @GET
    @Path("/{id}")
    public ProductDto findById(@PathParam("id") long id) {
        return catalog.findById(id)
                .map(ProductDto::from)
                .orElseThrow(() -> notFound(id));
    }

    @POST
    public Response create(@Valid NewProductDto dto, @Context UriInfo uriInfo) {
        Product created = catalog.add(dto.toDomain());
        URI location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(created.id())).build();
        return Response.created(location).entity(ProductDto.from(created)).build();   // 201 + Location
    }

    @PUT
    @Path("/{id}")
    public ProductDto update(@PathParam("id") long id, @Valid NewProductDto dto) {
        Product product = dto.toDomain().withId(id);
        if (!catalog.update(product)) throw notFound(id);
        return ProductDto.from(product);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") long id) {
        if (!catalog.delete(id)) throw notFound(id);
        return Response.noContent().build();   // 204
    }

    private static NotFoundException notFound(long id) {
        return new NotFoundException("Produit " + id + " introuvable");
    }
}
