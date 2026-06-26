# avis-utilisateur

Application Spring Boot pour gérer les inscriptions d'utilisateurs, l'activation par code, l'authentification JWT et la publication d'avis.

## Fonctionnalités

- Inscription d'un utilisateur avec validation de l'adresse email
- Génération d'un code de validation à 6 chiffres valable 10 minutes
- Envoi du code de validation par email (configuration Mailpit pour le développement local)
- Activation du compte utilisateur via code
- Authentification via `/api/connexion` avec retour d'un JWT
- Publication d'avis avec endpoint sécurisé `/api/avis`

## Architecture

- `src/main/java/com/dev/wizzy/avis/AvisUtilisateurApplication.java`
  - point d'entrée de l'application Spring Boot

- `controllers`
  - `UtilisateurController` : inscription, activation, connexion
  - `AvisController` : création d'avis

- `services`
  - `UtilisateurService` : traitement de l'inscription, activation et intégration Spring Security
  - `ValidationService` : génération du code de validation et envoi de la notification
  - `NotificationService` : envoi d'email via JavaMail
  - `AvisService` : persistance des avis

- `models`
  - `Utilisateur` : utilisateur avec rôle et flags d'activation
  - `Validation` : code de validation, date d'expiration et lien vers l'utilisateur
  - `Avis` : message d'avis et statut
  - `Role` / `TypeRole` : rôle utilisateur

- `repositorys`
  - `UtilisateurRepository`, `ValidationRepository`, `AvisRepository`

- `Configs`
  - `SystemConfig` : configuration Spring Security, `BCryptPasswordEncoder` et filtre JWT
  - `JwtService` : génération et validation des JWT
  - `JwtFilter` : extraction du token JWT et authentification de la requête

## Configuration

### Base de données

Dans `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/avis-utilisateur?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
```

### JWT

Clé secrète configurée dans `application.properties` :

```properties
app.jwt.secret-key=p7rvj9VckJaqFKbKBQxlGyLSATC0nPK5uH80Zenn5cs=
```

### Email local

Configuration Mailpit dans `application.properties` :

```properties
spring.mail.host=localhost
spring.mail.port=1025
spring.mail.properties.mail.smtp.auth=false
spring.mail.properties.mail.smtp.starttls.enable=false
spring.mail.properties.mail.debug=true
```

## Endpoints disponibles

- `POST /api/inscription`
  - Corps : `Utilisateur` JSON
  - Crée l'utilisateur et envoie un code de validation

- `POST /api/activation`
  - Corps : `{ "code": "123456" }`
  - Active le compte utilisateur si le code est valide

- `POST /api/connexion`
  - Corps : `{ "username": "email", "password": "motdepasse" }`
  - Retourne un JWT dans la réponse

- `POST /api/avis`
  - Corps : `Avis` JSON
  - Requête sécurisée : nécessite en-tête `Authorization: Bearer <token>`

## Exécution

```bash
./mvnw clean package
./mvnw spring-boot:run
```

## Notes importantes

- `SystemConfig` configure la sécurité pour rendre publics les endpoints d'inscription, d'activation et de connexion.
- Les autres routes nécessitent un JWT valide.
- En mode développement, Mailpit ou un serveur SMTP local doit être disponible sur `localhost:1025`.
- Le projet utilise Java 17 et Spring Boot 3.5.11.

## Améliorations possibles

- Gestion des erreurs HTTP plus structurée
- Renvoi de messages d'erreur JSON pour les exceptions métier
- Stockage plus sécurisé de la clé JWT
- Ajout d'une route de lecture/liste des avis
