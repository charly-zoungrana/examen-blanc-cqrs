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
