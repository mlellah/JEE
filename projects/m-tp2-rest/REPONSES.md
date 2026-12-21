
# TP2 – REST API : Réponses aux questions

## Question 1. Pourquoi renvoie-t-on des ProductDto et pas directement les Product du domaine ? Donnez deux raisons.

**Réponse :**

- Pour ne pas exposer directement le domaine : si le modèle `Product` change, le format JSON de l'API reste stable.
- Pour séparer le modèle interne de l'application du format de données échangé avec les clients de l'API.

## Question 2. Quel corps obtenez-vous pour 999 ? Est-il exploitable par l'application mobile (qui veut afficher un message clair) ?

**Réponse :**

On obtient une réponse avec le code HTTP `404 Not Found`, mais sans message explicatif dans le corps de la réponse.

Ce n'est donc pas exploitable directement par l'application mobile, car elle ne dispose pas d'un message clair à afficher à l'utilisateur.

## Question 3. Quel code obtenez-vous ? Lisez la console WildFly : quelle exception est levée, et par quelle classe ? Est-il normal qu'une erreur du client produise ce code ?

**Réponse :**

On obtient le code HTTP `500 Internal Server Error`.

Les exceptions `NullPointerException` et `IllegalArgumentException` sont levées par le constructeur de la classe `Product`.

Ce comportement n'est pas normal : une erreur provenant du client doit produire un code HTTP `400 Bad Request`, et non un code `500`.

La validation des entrées (S6-6) doit permettre d'intercepter ces erreurs avant qu'elles n'atteignent le domaine.

## Question 4. Quel code obtenez-vous maintenant (comparez avec la question 3) ? Qui a produit cette réponse ? Que contient-elle ?

**Réponse :**

Maintenant, j'obtiens le code HTTP `400 Bad Request`, alors qu'avant, j'obtenais `500 Internal Server Error`.

Ce n'est plus mon code qui produit directement cette réponse : c'est WildFly qui vérifie les données avant d'appeler la méthode `create()`, grâce aux contraintes définies sur `NewProductDto` et à l'annotation `@Valid`.

La réponse indique :
- Le champ qui contient une erreur (`price`).
- La raison de l'erreur (« must not be null » ou « must be greater than or equal to 0 »).
- La valeur envoyée (`-5`).

C'est un meilleur comportement, car l'erreur provient du client. Elle doit donc produire un code `400` et non un code `500`.

## Question 5. Pourquoi limiter size à 100 ?

**Réponse :**

Pour éviter qu'un client demande tous les produits en une seule requête (par exemple, `size=1000000`).

Une telle demande pourrait surcharger le serveur à cause de la lecture de toutes les données et de leur transformation en JSON. Elle pourrait également saturer la mémoire et la bande passante du client, notamment sur les appareils mobiles.

En limitant `size` à 100, chaque réponse reste légère et prévisible.

## Question 6. Pourquoi une erreur du client ne doit-elle jamais produire un code 5xx ?

**Réponse :**

Un code `5xx` signifie que le serveur rencontre un problème ou une erreur interne, alors qu'ici, c'est le client qui a envoyé des données incorrectes.

Avec un code `4xx`, le client comprend qu'il doit corriger sa requête. En revanche, avec un code `5xx`, il peut croire que le serveur rencontre un problème et réessayer sa requête en boucle.

Cela peut également déclencher inutilement des alertes dans les systèmes de surveillance.

J'ai constaté ce comportement avec la quantité égale à `0` : sans mapper, j'obtenais une erreur `500`. Après l'ajout de `InvalidRequestMapper`, j'obtiens correctement une réponse `400 Bad Request` avec le message :

**« La quantité doit être positive : 0 ».**
