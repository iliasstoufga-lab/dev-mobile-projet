# MIZAN — Smart Business Assistant

> Application Android de gestion commerciale et d'aide à la décision pour les petits commerces.

**Projet académique :** Développement Mobile — Master 1, EMSI  
**Auteurs :** Iliass Toufga et Hafidi Khaoula  
**Statut :** Jalon 1 — cadrage et documentation initiale

## Présentation

MIZAN vise à aider les petits commerçants à centraliser leurs produits, leurs stocks et leurs ventes dans une application Android simple, avec un tableau de bord et un fonctionnement hors-ligne. Le projet est conçu avec une architecture évolutive afin de pouvoir accueillir ultérieurement des fonctions d'analyse avancée.

## Fonctionnalités prévues — MVP

- Authentification et gestion de session.
- Tableau de bord : ventes et indicateurs calculés.
- Gestion des produits (création, consultation, modification, suppression).
- Suivi du stock et alertes de seuil bas.
- Enregistrement et historique des ventes.
- Recherche et filtrage.
- Cache local et consultation hors-ligne avec Room.
- Synchronisation avec le backend et état de synchronisation.
- États d'interface explicites : chargement, vide, erreur et contenu.

## Stack technique retenue

| Domaine | Technologie | Statut |
|---|---|---|
| Application Android | Java | Choisi |
| Interface | XML, ViewBinding, RecyclerView | Choisi |
| Architecture | MVVM + séparation inspirée de Clean Architecture | Choisi |
| Réseau | Volley | Choisi |
| JSON | Gson | À confirmer au jalon d'implémentation |
| Base locale | Room / SQLite | À confirmer au jalon d'implémentation |
| Backend | FastAPI / Python | Choisi |
| Base serveur | PostgreSQL | Choisi |

Aucune version de dépendance n'est figée dans ce jalon : les versions seront vérifiées avant intégration. Les endpoints documentés sont des propositions, pas des routes déjà implémentées.

## Architecture

Les responsabilités sont séparées en quatre zones :
- `presentation` : Activities, Fragments, ViewModels et vues XML.
- `domain` : règles métier, modèles, interfaces de repositories et cas d'utilisation.
- `data` : repositories, sources distante/locale, DTO, entités Room et mappers.
- `core` : réseau, sécurité, gestion d'erreurs et utilitaires transverses.

La présentation ne doit pas accéder directement à Volley ou Room. Les repositories arbitrent entre données locales et distantes. Voir [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Arborescence cible

```text
app/
  src/main/java/com/mizan/
    core/
    data/
    domain/
    presentation/
  src/main/res/
backend/
docs/
.github/
scripts/
```

## État actuel

Ce dépôt commence par le cadrage et la documentation. **Il ne contient pas encore une application Android Gradle compilable ni un backend fonctionnel.** Ces éléments seront ajoutés progressivement dans les jalons suivants.

## Installation et configuration

Les prérequis détaillés et versions seront fixés lors du jalon Android. Le fichier [.env.example](.env.example) illustre la configuration locale du backend. Copier ce fichier vers `.env` pour un environnement local et ne jamais publier les secrets.

## Qualité et critères d'acceptation

- Les données déjà mises en cache restent consultables sans connexion.
- Une erreur réseau ne doit pas effacer silencieusement une modification locale.
- Une vente ne doit pas rendre le stock négatif, sauf règle métier explicitement décidée.
- Les états Loading / Empty / Error / Content sont distinguables.
- Les opérations métier sont testées indépendamment de l'interface.
- Aucun token, mot de passe, clé privée ou keystore ne doit être commité.

## Roadmap

1. Cadrage, architecture et contrat API initial.
2. Initialisation Android, configuration Gradle, réseau et sécurité.
3. Domaine, Room, Volley et repositories.
4. Authentification, produits, ventes et écrans.
5. Tests, CI/CD et préparation de la soutenance.
6. Évolutions PFE : prévisions évaluées, recommandations et assistant métier.

## Équipe

- **Iliass Toufga**
- **Hafidi Khaoula**

Voir [AUTHORS.md](AUTHORS.md) pour les crédits du projet.
