package mr.univ.boutique.infrastructure.persistence;

import jakarta.persistence.EntityManager;
import mr.univ.boutique.application.Catalog;
import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceContext;

import java.time.LocalDateTime;

/**
 * Catalogue en base de données. Il remplacera InMemoryCatalog sans modifier ni
 * le domaine ni l'API REST.
 * TODO S9-3 (à la fin) : ajoutez ici @ApplicationScoped, et RETIREZ-le
 * d'InMemoryCatalog
 * (sinon CDI trouve deux beans Catalog : erreur WELD-001409 au déploiement).
 */

@ApplicationScoped
public class JpaCatalog implements Catalog {

    @Inject
    AuditLog auditLog;

    // TODO S9-2 : faire injecter l'EntityManager géré par le serveur
    // (@PersistenceContext(unitName = "boutiquePU"))

    @PersistenceContext(unitName = "boutiquePU")
    EntityManager em;

    @Override
    public List<Product> findAll() {
        return em.createQuery("SELECT p FROM ProductEntity p ORDER BY p.id", ProductEntity.class)
                .getResultList().stream()
                .map(ProductEntity::toDomain) // entité → domaine
                .toList();
        // throw new UnsupportedOperationException("TODO S9-2");
    }

    @Override
    public Optional<Product> findById(long id) {
        return Optional.ofNullable(em.find(ProductEntity.class, id)) // null si absent
                .map(ProductEntity::toDomain);
        // throw new UnsupportedOperationException("TODO S9-2");
    }

    // TODO S9-2 : les trois méthodes qui MODIFIENT la base ont besoin d'une
    // transaction :
    // annotez-les @Transactional (jakarta.transaction.Transactional)

    //  @Transactional(Transactional.TxType.REQUIRES_NEW)
    // public void record(String action) {
    //     em.persist(new AuditEntry(LocalDateTime.now(), action));
    // }


    @Override
    @Transactional
    public Product add(Product product) {

        auditLog.record("Tentative d'ajout : " + product.name());

        // this.record("Tentative d'ajout : " + product.name());

        ProductEntity entity = new ProductEntity(product.name(), product.price(), product.stock());
        em.persist(entity);
        // if (product.name().startsWith("Test")) throw new
        // IllegalStateException("Annulation de test");

        if (product.price().compareTo(new BigDecimal("1000000")) > 0) {
            throw new IllegalArgumentException("Prix supérieur au plafond de 1000000 MRU");
        }

        return entity.toDomain();
        // throw new UnsupportedOperationException("TODO S9-2");
    }

    @Override
    @Transactional
    public boolean update(Product product) {
        ProductEntity entity = em.find(ProductEntity.class, product.id());
        if (entity == null)
            return false;
        entity.updateFrom(product);
        return true;
        // throw new UnsupportedOperationException("TODO S9-2");
    }

    @Override
    @Transactional
    public boolean delete(long id) {
        // TODO S9-2 : em.find → false si null ; sinon em.remove(entity)

        ProductEntity entity = em.find(ProductEntity.class, id);

        if (entity == null)
            return false;

        em.remove(entity);

        return true;

        // throw new UnsupportedOperationException("TODO S9-2");
    }
}
