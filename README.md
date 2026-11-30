# Système Distribué E-Commerce — Architecture Microservices (CQRS & Event Sourcing)

Projet réalisé dans le cadre de l'examen de **Systèmes Distribués** (ENSET Mohammedia — Filières d'ingénieurs GLSID & II-BDCC, Pr. Mohamed YOUSSFI).

L'application implémente une architecture distribuée orientée événements respectant les patterns **CQRS (Command Query Responsibility Segregation)** et **Event Sourcing** avec **Axon Framework**, **Axon Server**, **Spring Cloud**, **Apache Kafka Streams**, **MySQL**, **Spring Security (JWT)**, **Angular** et **Docker**.

---

## 1. Architecture Technique

![Architecture Technique](captures/architecture-technique.png)

### Composants de l'architecture

- **Couche Présentation** :
  - **Frontend Angular** & clients HTTP/REST interagissant exclusivement via l'**API Gateway**.
- **Services Techniques (Spring Cloud)** :
  - **Configuration Service** : centralisation des configurations des microservices.
  - **Discovery Service (Eureka)** : enregistrement et découverte dynamique des services.
  - **API Gateway** : point d'entrée unique, routage des requêtes REST et contrôle d'accès JWT.
  - **Auth-Service (Spring Security & JWT)** : authentification et génération/validation des jetons JWT.
- **Microservices Fonctionnels (CQRS & Event Sourcing)** :
  - **Customer-Service** : gestion des clients (Command / Query + base MySQL dédiée).
  - **Inventory-Service** : gestion des catégories et des produits (Command / Query + base MySQL dédiée).
  - **Order-Service** : gestion des commandes et lignes de commandes (Command / Query + base MySQL dédiée, publication d'événements vers Kafka).
- **Temps Réel & Infrastructure Événementielle** :
  - **Axon Server** (Docker) : Event Store et bus distribués (*Command Bus*, *Event Bus*, *Query Bus*).
  - **Apache Kafka** (Docker) : broker de messages recevant les événements de commandes (`order-events`).
  - **Analytics-Service (Kafka Streams)** : agrégation en temps réel du nombre et du montant total des commandes sur une fenêtre temporelle glissante/fixe de **5 secondes**.

---

## 2. Diagramme de Classes Global

![Diagramme de Classes Global](captures/diagramme-classes.jpg)

### Modèle du domaine

| Microservice | Entités / Agrégats | Énumérations |
| :--- | :--- | :--- |
| **Customer-Service** | `Customer` (`id`, `nom`, `adresse`, `email`, `telephone`) | — |
| **Inventory-Service** | `Category` (`id`, `nom`, `description`), `Product` (`id`, `nom`, `prix`, `quantiteStock`, `etat`) | `ProductState` (`DISPONIBLE`, `RUPTURE`, `PRODUCTION`, `ABANDON`) |
| **Order-Service** | `Order` (`id`, `dateCommande`, `dateLivraison`, `adresseLivraison`, `statut`, `customerId`), `OrderLine` (`id`, `quantite`, `prixUnitaire`, `remise`, `productId`) | `OrderStatus` (`CREE`, `ACTIVEE`, `ABANDONNEE`, `EN_PREPARATION`, `EXPEDIEE`, `LIVREE`) |
| **Analytics-Service** | `OrderAnalytics` (`windowStart`, `windowEnd`, `nbCommandes`, `totalCommandes`) | — |

---

## 3. Avancement du Projet

- [x] **Étape 1** : Architecture technique du projet
- [x] **Étape 2** : Diagramme de classe global du projet
- [x] **Étape 3** : Déploiement d'Axon Server et Kafka Broker (Docker)
- [x] **Étape 4** : Microservice `Customer-Service`
- [x] **Étape 5** : Microservice `Inventory-Service`
- [x] **Étape 6** : Microservice `Order-Service`
- [x] **Étape 7** : Services techniques (`Config-Service`, `Discovery-Service`, `Gateway-Service`)
- [x] **Étape 8** : Microservice `Analytics-Service` (Kafka Streams — fenêtre 5s)
- [ ] **Étape 9** : Application Frontend (**Angular**)
- [ ] **Étape 10** : Sécurisation (**Spring Security & JWT**)
- [x] **Étape 11** : Script `docker-compose.yml` complet

---

## 4. Compilation et déploiement avec Jenkins

Les images des microservices copient les JAR générés dans `target/`. Jenkins exécute le build Maven du reactor, construit les images, puis démarre les services. Le job `build-and-deploy` est créé automatiquement au premier lancement de Jenkins.

Depuis ce dossier (`examen-blanc-cqrs`), démarrer Jenkins :

```powershell
docker compose --profile ci up -d --build jenkins
```

Lire le mot de passe initial et ouvrir Jenkins :

```powershell
docker exec examen-jenkins cat /var/jenkins_home/secrets/initialAdminPassword
```

Ouvrir <http://localhost:8089>, déverrouiller Jenkins avec ce mot de passe et terminer l’assistant. Le job `build-and-deploy` apparaît ensuite dans Jenkins. Cliquer sur **Build Now** : il compile les sept modules Maven, fabrique les images des six microservices et démarre toute la stack après que ses dépendances sont prêtes.

Après ce premier build, la stack peut aussi être relancée directement depuis ce dossier avec :

```powershell
docker compose up -d
```

Pour suivre les services : `docker compose ps`; pour consulter leurs logs : `docker compose logs -f`.

### Ordre de démarrage

Compose attend les vérifications de santé avant de démarrer les dépendants :

- PostgreSQL clients, inventaire et commandes, Axon Server, et Eureka démarrent avant leurs microservices respectifs.
- Kafka démarre avant `order-service` et `analytics-service`.
- Eureka démarre avant `config-service` et `gateway-service`; la Gateway attend aussi Config Server.
- La compilation Maven est une étape Jenkins préalable à la construction des images. `docker compose up -d` démarre les images déjà construites.

Le conteneur Jenkins accède au socket Docker de l’hôte pour construire les images et piloter Compose. Cela lui donne les mêmes privilèges que l’utilisateur administrateur Docker de la machine.

Le service Axon utilise des volumes nommés distincts pour ses données, événements, configuration et journal de réplication. Les anciens volumes Axon restent sur la machine après le changement de store; ils ne sont pas supprimés par cette configuration.
