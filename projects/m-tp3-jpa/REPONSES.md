# TP 3 — Persistance JPA et transactions

## Question 1
Le domaine doit rester en Java pur : il ne doit dépendre de rien, même pas d'une annotation JPA.

## Question 2
Erreur `WELD-001409: Ambiguous dependencies for type Catalog` : les deux classes sont des beans de type `Catalog`, Weld ne sait pas lequel injecter. Solution : retirer `@ApplicationScoped` de `InMemoryCatalog`.

## Question 3
Non, le produit n'est pas enregistré. Le `insert` apparaît quand même dans la console, mais `@Transactional` annule la transaction (rollback) car une `RuntimeException` est levée.

## Question 4
`add()` est en `REQUIRED` : il ouvre une transaction, et l'exception du plafond l'annule (rollback). `record()` est en `REQUIRES_NEW` : il suspend la transaction de `add()`, ouvre la sienne et la valide (commit). Le rollback de `add()` ne l'atteint donc pas : le collier est absent des produits mais présent dans l'audit. Sans `REQUIRES_NEW`, `record()` rejoint la transaction de `add()` et est annulé avec elle : la ligne du collier disparaît de l'audit.

## Question 5
Non, la tentative n'est plus journalisée. `@Transactional` est un intercepteur, et un intercepteur ne s'exécute que si l'appel passe par le proxy CDI. Avec `this.record()`, on appelle directement l'objet, sans proxy, donc `REQUIRES_NEW` est ignoré : `record()` s'exécute dans la transaction de `add()` et est annulé avec elle.