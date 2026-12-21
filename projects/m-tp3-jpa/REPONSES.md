# TP 3 — Persistance JPA et transactions (partie 1)

## Question 1. Pourquoi une classe ProductEntity séparée plutôt que d'annoter directement Product du domaine ? (pensez à ce que deviendrait le domaine, qui est aujourd'hui en Java pur.)
Le domaine doit rester en Java pur : il ne doit dépendre de rien, même pas d'une annotation JPA.

## Question 2. Que se passe-t-il si les deux classes gardent @ApplicationScoped ? 
Erreur `WELD-001409: Ambiguous dependencies for type Catalog` : les deux classes sont des beans de type `Catalog`, Weld ne sait pas lequel injecter. Solution : retirer `@ApplicationScoped` de `InMemoryCatalog`.

## Question 3. Le produit a-t-il été enregistré ? Le insert into product est-il quand même apparu dans la console ? Expliquez avec le rôle de @Transactional .a
console ? Expliquez avec le rôle de @Transactional .
Non, le produit n'est pas enregistré. Le `insert` apparaît quand même dans la console, mais `@Transactional` annule la transaction (rollback) car une `RuntimeException` est levée.
