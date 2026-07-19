# 📚 Bibliothèque Management — CI/CD avec Spring Boot, Jenkins et SonarQube

## 📌 Présentation

**Bibliothèque Management** est une application backend développée avec **Spring Boot** pour gérer les livres, les membres et les emprunts d’une bibliothèque.

Ce projet a également servi de support à la mise en place d’une chaîne **CI/CD complète** avec :

- Git et GitHub ;
- Jenkins ;
- Maven ;
- JUnit 5 ;
- JaCoCo ;
- SonarQube ;
- GitHub Webhook ;
- ngrok ;
- notifications Gmail ;
- déploiement simulé d’un fichier JAR.

L’objectif principal est d’automatiser toutes les étapes importantes du cycle de développement, depuis le `git push` jusqu’au déploiement du fichier exécutable.

---

## 🎯 Objectifs du projet

Le projet permet de :

- gérer les livres ;
- gérer les membres ;
- enregistrer les emprunts ;
- exposer les fonctionnalités avec une API REST ;
- enregistrer les données dans une base H2 ;
- exécuter automatiquement les tests ;
- mesurer la couverture du code ;
- analyser la qualité avec SonarQube ;
- générer un fichier JAR ;
- archiver les artefacts dans Jenkins ;
- copier automatiquement le JAR dans un dossier de déploiement ;
- envoyer une notification par e-mail ;
- déclencher automatiquement le pipeline après chaque `git push`.

---

## 🛠️ Technologies utilisées

| Technologie | Rôle |
|---|---|
| Java 17 | Langage principal |
| Spring Boot | Développement de l’application |
| Spring Web | Création des API REST |
| Spring Data JPA | Accès aux données |
| Hibernate | Mapping objet-relationnel |
| H2 Database | Base de données embarquée |
| Maven | Gestion des dépendances et du build |
| JUnit 5 | Tests automatisés |
| JaCoCo | Mesure de la couverture |
| SonarQube | Analyse de la qualité du code |
| Jenkins | Automatisation CI/CD |
| Git | Gestion des versions |
| GitHub | Hébergement du code source |
| ngrok | Exposition de Jenkins vers GitHub |
| Gmail SMTP | Notifications automatiques |
| Postman | Test des API REST |

---

## 🏗️ Architecture de l’application

L’application suit une architecture en couches :

```text
Client / Postman
        │
        ▼
REST Controller
        │
        ▼
Service métier
        │
        ▼
Repository Spring Data JPA
        │
        ▼
Base de données H2
```

### Organisation des packages

```text
src/
├── main/
│   ├── java/
│   │   └── .../bibliotheque/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── repository/
│   │       └── service/
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── .../bibliotheque/
            ├── LivreTest.java
            ├── LivreServiceTest.java
            ├── MembreServiceTest.java
            └── EmpruntServiceTest.java
```

---

## 📦 Entités principales

### Livre

Représente un ouvrage disponible dans la bibliothèque.

Exemples d’attributs :

- `id`
- `titre`
- `auteur`
- `disponible`

### Membre

Représente une personne inscrite à la bibliothèque.

Exemples d’attributs :

- `id`
- `nom`
- `email`

### Emprunt

Représente l’emprunt d’un livre par un membre.

Exemples d’attributs :

- `id`
- `dateEmprunt`
- `dateRetour`
- `livre`
- `membre`

---

## 🔗 Relations JPA

```text
Membre 1 -------- N Emprunt N -------- 1 Livre
```

Un emprunt doit obligatoirement être associé à :

- un membre existant ;
- un livre existant.

Il faut donc créer le livre et le membre avant d’enregistrer un emprunt.

---

## 🌐 API REST

L’application expose des endpoints pour les livres, les membres et les emprunts.

### Exemples

```http
GET /api/livres
POST /api/livres
GET /api/livres/{id}
DELETE /api/livres/{id}
```

```http
GET /api/membres
POST /api/membres
GET /api/membres/{id}
DELETE /api/membres/{id}
```

```http
GET /api/emprunts
POST /api/emprunts
GET /api/emprunts/{id}
DELETE /api/emprunts/{id}
```

Les endpoints ont été testés avec **Postman**.

---

## 🗄️ Base de données H2

L’application utilise une base H2 en mémoire.

### Configuration principale

```properties
spring.application.name=bibliotheque-management
server.port=8081

spring.datasource.url=jdbc:h2:mem:bibliotheque
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### Console H2

```text
http://localhost:8081/h2-console
```

### Connexion

```text
JDBC URL : jdbc:h2:mem:bibliotheque
Username : sa
Password : vide
```

> Les données disparaissent lorsque l’application est arrêtée, car la base est en mémoire.

---

## ▶️ Lancer l’application

### Prérequis

- Java 17
- Maven ou Maven Wrapper
- Git

### Avec Maven Wrapper sous Windows

```powershell
mvnw.cmd spring-boot:run
```

### Avec Maven

```powershell
mvn spring-boot:run
```

L’application sera disponible sur :

```text
http://localhost:8081
```

---

## 🧪 Tests automatisés

Des tests JUnit ont été ajoutés pour :

- `LivreService`
- `MembreService`
- `EmpruntService`
- l’entité `Livre`
- le chargement du contexte Spring Boot

### Lancer les tests

```powershell
mvnw.cmd test
```

ou :

```powershell
mvn test
```

### Résultat obtenu

```text
15 tests
0 échec
0 erreur
```

---

## 📊 Couverture avec JaCoCo

JaCoCo mesure les lignes, méthodes et classes exécutées par les tests.

### Générer le rapport

```powershell
mvnw.cmd clean verify
```

Le rapport HTML est généré dans :

```text
target/site/jacoco/index.html
```

### Résultats

- couverture globale : **58 %**
- package `service` : **100 %**
- package `controller` : couverture encore améliorable

Cette progression a été obtenue après l’ajout de tests pour les trois services principaux.

---

## 🔍 Analyse SonarQube

SonarQube analyse :

- la maintenabilité ;
- les bugs potentiels ;
- les vulnérabilités ;
- les duplications ;
- la couverture JaCoCo ;
- la dette technique.

### URL locale

```text
http://localhost:9000
```

### Résultat final

```text
Quality Gate : PASSED
```

Autres résultats observés :

- `0 New Issues`
- `0.0 % Duplications`
- couverture importée depuis JaCoCo

---

## ⚙️ Pipeline Jenkins

Le projet contient un `Jenkinsfile` versionné avec le code source.

Le pipeline réalise automatiquement les étapes suivantes :

```text
GitHub
   │
   ▼
Checkout
   │
   ▼
Build Maven
   │
   ▼
Tests JUnit
   │
   ▼
JaCoCo
   │
   ▼
Analyse SonarQube
   │
   ▼
Vérification du JAR
   │
   ▼
Déploiement simulé
   │
   ▼
Archivage
   │
   ▼
Notification Gmail
```

### Stages principaux

| Stage | Description |
|---|---|
| Checkout | Récupération du code depuis GitHub |
| Build | Compilation Maven |
| Tests et JaCoCo | Exécution des tests et génération du rapport |
| Analyse SonarQube | Analyse de la qualité |
| Vérification du package | Vérification du fichier JAR |
| Deploy | Copie du JAR dans le dossier de déploiement |
| Post Actions | Archivage et notification |

---

## 📁 Déploiement simulé

Le pipeline copie automatiquement le fichier :

```text
bibliotheque-management-0.0.1-SNAPSHOT.jar
```

dans :

```text
C:\Deploy\bibliotheque-management
```

Cette étape simule un déploiement vers un environnement de production.

---

## 📧 Notifications Gmail

Jenkins envoie un e-mail après l’exécution du pipeline.

Deux situations sont gérées :

### Succès

```text
Build réussi - nom-du-job #numéro
```

### Échec

```text
Build échoué - nom-du-job #numéro
```

L’e-mail contient notamment :

- le nom du job ;
- le numéro du build ;
- le statut ;
- un lien vers Jenkins ;
- un lien vers la console en cas d’échec.

Les identifiants Gmail sont stockés dans **Jenkins Credentials** et ne sont jamais ajoutés au dépôt GitHub.

---

## 🔄 Déclenchement automatique avec GitHub Webhook

GitHub ne peut pas accéder directement à Jenkins lorsqu’il fonctionne sur :

```text
http://localhost:8080
```

Pour résoudre ce problème, Jenkins est temporairement exposé avec ngrok.

### Démarrer ngrok

```powershell
ngrok http 8080
```

ngrok fournit une URL HTTPS publique similaire à :

```text
https://xxxxxxxx.ngrok-free.app
```

### URL du webhook

```text
https://xxxxxxxx.ngrok-free.app/github-webhook/
```

### Événement GitHub

```text
Just the push event
```

### Déclencheur Jenkins

```text
GitHub hook trigger for GITScm polling
```

Après chaque :

```powershell
git push origin main
```

GitHub envoie un événement au webhook et Jenkins démarre automatiquement.

Dans la console Jenkins, le déclenchement est confirmé par :

```text
Started by GitHub push by yasser-codes
```

---
## 🔐 Sécurité

Les secrets ne doivent jamais être ajoutés dans GitHub.

Les éléments suivants sont stockés dans Jenkins Credentials :

- token SonarQube ;
- mot de passe d’application Gmail ;
- éventuels identifiants Git privés.

Le fichier README ne contient donc aucun secret réel.

---

## 📈 Résultats finaux

| Élément | Résultat |
|---|---|
| Application Spring Boot | Fonctionnelle |
| API REST | Fonctionnelles |
| Base H2 | Fonctionnelle |
| Tests Maven | 15 tests réussis |
| JaCoCo global | 58 % |
| JaCoCo services | 100 % |
| SonarQube | Quality Gate Passed |
| Jenkins Pipeline | SUCCESS |
| JAR généré | Oui |
| Déploiement simulé | Réussi |
| Archivage Jenkins | Réussi |
| Notification Gmail | Réussie |
| GitHub Webhook | Fonctionnel |
| Déclenchement automatique | Fonctionnel |

---

## 🚀 Améliorations futures

Le projet peut être amélioré avec :

- PostgreSQL ou MySQL ;
- Spring Security et JWT ;
- Swagger / OpenAPI ;
- tests MockMvc pour les controllers ;
- Docker ;
- Docker Compose ;
- déploiement sur Linux ;
- déploiement cloud ;
- Quality Gate bloquant ;
- GitHub Actions ;
- Kubernetes.

---

## 📂 Arborescence simplifiée

```text
bibliotheque-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
│       └── java/
├── target/
├── Jenkinsfile
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## 👤 Auteur

**Yasser El Khanchouf**

Projet réalisé dans le cadre du module :

---

## 📄 Licence

Ce projet est réalisé dans un cadre académique et pédagogique.
