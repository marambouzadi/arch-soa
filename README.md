Question 1 : VehiculeResponseDTO contient l'id et le statut, alors que VehiculeRequestDTO ne les contient pas. Pourquoi ?

Les deux DTO ne jouent pas le même rôle. VehiculeRequestDTO décrit ce que le client a le droit d'envoyer pour créer un véhicule. L'id n'en fait pas partie, car c'est la base de données qui l'attribue (GenerationType.IDENTITY). Le statut non plus, car c'est le serveur qui décide de l'état initial : le mapper le force à DISPONIBLE. Si ces deux champs étaient acceptés en entrée, un client pourrait choisir lui-même un identifiant ou créer un véhicule directement « en maintenance », ce qui n'a pas de sens.

VehiculeResponseDTO, lui, décrit ce que le serveur renvoie. Le client a besoin de l'id pour retrouver, modifier ou supprimer le véhicule ensuite, et du statut pour savoir s'il peut être loué. Ces champs ont donc leur place dans la réponse, mais pas dans la requête.

Question 2 : Pourquoi la conversion toDto doit-elle s'exécuter dans la méthode @Transactional du service et pas dans le contrôleur ?

Pour construire le DTO, toDto lit l'agence du véhicule (pour agenceNom) et sa liste d'équipements (pour les libellés). Ces associations sont chargées en mode LAZY : Hibernate ne va les chercher en base qu'au moment où on y accède, et seulement si la session est encore ouverte. Or cette session n'existe que pendant l'exécution de la méthode @Transactional du service.

Si la conversion avait lieu dans le contrôleur, la transaction serait déjà terminée et l'accès à agence ou equipements provoquerait une LazyInitializationException. Faire la conversion dans le service règle ce problème et respecte aussi le découpage en couches : le service manipule les entités, et le contrôleur ne reçoit que des DTO prêts à être renvoyés en JSON.

Question 3 : Pourquoi place-t-on les contraintes de validation sur le DTO de requête plutôt que sur l'entité Vehicule ?

Le DTO de requête est la porte d'entrée de l'API : c'est l'objet qui reçoit les données brutes envoyées par le client. En y plaçant les contraintes et en ajoutant @Valid dans le contrôleur, les données invalides sont rejetées tout de suite, avec une réponse 400 claire, avant d'arriver dans le service ou en base.

L'entité ne convient pas à ce rôle, parce qu'elle ne correspond pas à ce que le client envoie. Elle contient des champs qu'il ne saisit pas (id, statut, les réservations, les maintenances) et un objet Agence là où la requête ne transmet qu'un agenceId. Les règles de saisie peuvent aussi varier selon l'opération (création ou modification), alors que l'entité est unique et sert d'abord à la persistance. Valider sur le DTO permet donc d'adapter les règles à chaque cas d'usage sans alourdir le modèle JPA.
