package mr.univ.boutique.web.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.UriInfo;
import mr.univ.boutique.application.Catalog;

import jakarta.ws.rs.core.Response;
import java.net.URI;
import mr.univ.boutique.domain.Product;
import jakarta.ws.rs.core.Context;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.util.List;

/** http://localhost:8080/boutique-api/api/products */
@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class ProductResource {

    @Inject
    Catalog catalog;

    /**
     * GET /api/products → 200 + liste JSON. MODÈLE : déjà écrit, inspirez-vous-en.
     */
    // @GET
    // public List<ProductDto> list() {
    // return catalog.findAll().stream().map(ProductDto::from).toList();
    // }

    @GET
    public List<ProductDto> list(@QueryParam("page") @DefaultValue("0") @Min(0) int page,
            @QueryParam("size") @DefaultValue("20") @Min(1) @Max(100) int size) {
        return catalog.findAll().stream()
                .skip((long) page * size) // sauter les pages précédentes
                .limit(size) // garder une page
                .map(ProductDto::from)
                .toList();
    }

    // TODO S6-2 : GET /api/products/{id}
    // → 200 + le produit ; 404 s'il n'existe pas : throw new
    // NotFoundException("Produit " + id + " introuvable")
    // Annotations : @GET, @Path("/{id}"), @PathParam("id") sur le paramètre long id

    @GET
    @Path("/{id}")
    public ProductDto findById(@PathParam("id") long id) {

        return catalog.findById(id).map(ProductDto::from)
                .orElseThrow(() -> new NotFoundException("Produit " + id + " introuvable"));

    }

    // TODO S6-3 : POST /api/products (corps : NewProductDto)
    // → 201 Created + en-tête Location + le produit créé
    // Aide : paramètre @Context UriInfo uriInfo, puis
    // URI location =
    // uriInfo.getAbsolutePathBuilder().path(String.valueOf(created.id())).build();
    // return Response.created(location).entity(ProductDto.from(created)).build();

    @POST
    public Response create(@Valid NewProductDto dto, @Context UriInfo uriInfo) {
        Product created = catalog.add(dto.toDomain());
        URI location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(created.id())).build();
        return Response.created(location).entity(ProductDto.from(created)).build();
    }

    // TODO S6-5 : PUT /api/products/{id} → 200 + produit modifié ; 404 si absent
    // (catalog.update renvoie false)

    @PUT
    @Path("/{id}")
    public ProductDto update(@PathParam("id") long id, @Valid NewProductDto dto) {
        Product product = dto.toDomain().withId(id);
        if (!catalog.update(product)) {
            throw new NotFoundException("Produit " + id + " introuvable");
        }

        return ProductDto.from(product);
    }

    // TODO S6-5 : DELETE /api/products/{id} → 204 No Content ; 404 si absent
    // (catalog.delete renvoie false)

    @DELETE
    @Path("/{id}")
    public Response detele(@PathParam("id") long id) {

        if (!catalog.delete(id)) {
            throw new NotFoundException("Produit " + id + " introuvable");
        }
        return Response.noContent().build();

    }
}
