package mr.univ.boutique.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AuditLog {

    @PersistenceContext(unitName = "boutiquePU")
    EntityManager em;

   @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void record(String action) {
        em.persist(new AuditEntry(LocalDateTime.now(), action));
    }

    public List<AuditEntry> findAll() {
        return em.createQuery("SELECT a FROM AuditEntry a ORDER BY a.id",
                AuditEntry.class).getResultList();
    }
}