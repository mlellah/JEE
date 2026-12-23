# TP 3 — Persistance JPA et transactions

> **Question 1.** Pourquoi une classe `ProductEntity` séparée plutôt que d'annoter directement `Product` du domaine ? (pensez à ce que deviendrait le domaine, qui est aujourd'hui en Java pur.)

Le domaine doit rester en Java pur : il ne doit dépendre de rien, même pas d'une annotation JPA.

> **Question 2.** Que se passe-t-il si les deux classes gardent `@ApplicationScoped` ?

Erreur `WELD-001409: Ambiguous dependencies for type Catalog` : les deux classes sont des beans de type `Catalog`, Weld ne sait pas lequel injecter. Solution : retirer `@ApplicationScoped` de `InMemoryCatalog`.

> **Question 3.** Le produit a-t-il été enregistré ? Le `insert into product` est-il quand même apparu dans la console ? Expliquez avec le rôle de `@Transactional`.

Non, le produit n'est pas enregistré. Le `insert` apparaît quand même dans la console, mais `@Transactional` annule la transaction (rollback) car une `RuntimeException` est levée.

> **Question 4.** Expliquez ce résultat avec `REQUIRED` (le type par défaut, utilisé par `add`) et `REQUIRES_NEW` (utilisé par `record`). Retirez `(Transactional.TxType.REQUIRES_NEW)` de `record`, redéployez et rejouez : que devient la ligne d'audit du collier ? Remettez `REQUIRES_NEW`.

`add()` est en `REQUIRED` : il ouvre une transaction, et l'exception du plafond l'annule (rollback). `record()` est en `REQUIRES_NEW` : il suspend la transaction de `add()`, ouvre la sienne et la valide (commit). Le rollback de `add()` ne l'atteint donc pas : le collier est absent des produits mais présent dans l'audit. Sans `REQUIRES_NEW`, `record()` rejoint la transaction de `add()` et est annulé avec elle : la ligne du collier disparaît de l'audit.

> **Question 5.** La tentative est-elle encore journalisée ? Pourquoi l'annotation `@Transactional` est-elle ignorée lors d'un appel `this.methode()` ? (indice : `@Transactional` est un intercepteur, et les intercepteurs passent par le proxy CDI vu au TP 1.)

Non, la tentative n'est plus journalisée. `@Transactional` est un intercepteur, et un intercepteur ne s'exécute que si l'appel passe par le proxy CDI. Avec `this.record()`, on appelle directement l'objet, sans proxy, donc `REQUIRES_NEW` est ignoré : `record()` s'exécute dans la transaction de `add()` et est annulé avec elle.