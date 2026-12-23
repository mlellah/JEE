package mr.univ.boutique.web.api;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import mr.univ.boutique.infrastructure.persistence.AuditLog;

@Path("/audit")
@Produces(MediaType.APPLICATION_JSON)
@RequestScoped
public class AuditResource {
    public record AuditDto(long id, String date, String action) {
    }

    @Inject
    AuditLog auditLog;

    @GET
    public List<AuditDto> list() {
        return auditLog.findAll().stream()
                .map(a -> new AuditDto(a.getId(), a.getDate().toString(), a.getAction()))
                .toList();
    }
}