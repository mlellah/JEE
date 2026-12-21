package mr.univ.boutique.infrastructure.persistence;

import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;

import jakarta.persistence.* ;

/** Entité JPA : la table « product ». Séparée du domaine, qui reste en Java pur. */
// TODO S9-1 : faites de cette classe une entité JPA liée à la table « product »  (@Entity, @Table(name = "product"))

@Entity
@Table(name = "product")
public class ProductEntity {

    // TODO S9-1 : clé primaire générée par la base  (@Id, @GeneratedValue(strategy = GenerationType.IDENTITY))
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO S9-1 : colonne obligatoire de 120 caractères maximum  (@Column(nullable = false, length = 120))
    @Column(nullable = false, length = 120)
    private String name;

    // TODO S9-1 : colonne obligatoire, 2 décimales  (@Column(nullable = false, precision = 10, scale = 2))
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    private int stock;

    protected ProductEntity() { }   // requis par JPA

    public ProductEntity(String name, BigDecimal price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    /** Entité → domaine */
    public Product toDomain() {
        return new Product(id, name, price, stock);
    }

    /** Recopie les valeurs d'un produit du domaine (modification). */
    public void updateFrom(Product product) {
        this.name = product.name();
        this.price = product.price();
        this.stock = product.stock();
    }
}
