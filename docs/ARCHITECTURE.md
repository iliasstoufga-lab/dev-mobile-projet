# Architecture logicielle — MIZAN

**Auteurs : Iliass Toufga et Hafidi Khaoula**

## Objectifs

L'architecture doit être testable, maintenable et défendable à la soutenance. Elle sépare l'interface, les règles métier et les mécanismes d'accès aux données.

## Organisation

- **presentation** : Activities, Fragments, ViewModels, adaptateurs et vues XML.
- **domain** : entités métier, interfaces de repositories et cas d'utilisation. Cette couche ne dépend pas d'Android ni des bibliothèques réseau.
- **data** : implémentations des repositories, DTO, entités Room, DAO, sources distante/locale et mappers.
- **core** : configuration réseau, sécurité, gestion centralisée des erreurs et utilitaires.

## Flux de données

```mermaid
flowchart TD
 UI[Activity / Fragment / XML] --> VM[ViewModel]
 VM --> UC[UseCase]
 UC --> RI[Repository interface]
 RI --> RP[Repository implementation]
 RP --> ROOM[Room / LocalDataSource]
 RP --> REMOTE[RemoteDataSource]
 REMOTE --> VOLLEY[Volley RequestQueue]
 VOLLEY --> API[FastAPI REST API]
 API --> DB[(PostgreSQL)]
 ROOM --> RP
```

Les vues ne connaissent ni Volley, ni DAO, ni DTO. Les opérations I/O ne s'exécutent pas sur le thread principal.

## Stratégie offline-first

Room sert de source locale observable pour l'interface. Le repository lit d'abord les données locales, déclenche l'actualisation distante lorsque cela est possible, puis persiste la réponse dans Room. Une opération créée hors-ligne doit être enregistrée avec un état de synchronisation et un identifiant local stable.

États envisagés : `PENDING`, `SYNCED`, `FAILED`. La résolution des conflits et l'idempotence des ventes restent à définir avant une synchronisation de production.

## Volley : précautions

- Utiliser une RequestQueue singleton avec le contexte Application.
- Centraliser la construction des requêtes et le mapping des erreurs.
- Associer des tags aux requêtes et les annuler lorsque le cycle de vie le nécessite.
- Ne pas relancer aveuglément les POST de vente : une clé d'idempotence côté serveur est nécessaire.
- Ne jamais conserver de référence Activity dans un singleton réseau.

## Décisions et compromis

- Java + XML/ViewBinding : cohérent avec le choix Java et compatible avec une UI Android classique ; plus de code de liaison que Compose.
- MVVM + couches : facilite les tests et limite le couplage ; introduit davantage de fichiers et d'interfaces.
- Room : rend les lectures locales fiables ; nécessite une politique explicite de migration et de synchronisation.
- Volley : retenu pour le projet ; son intégration doit rester encapsulée afin de pouvoir remplacer la couche HTTP si nécessaire.

## Cycle de vie et performance

Les ViewModels portent l'état d'écran et survivent aux changements de configuration. Les vues observent cet état sans relancer automatiquement les opérations métier à chaque recréation. Les listes utilisent RecyclerView et des mises à jour différentielles lorsque pertinent.

## Sécurité

Aucun secret serveur ne doit être embarqué dans l'APK. Les communications distantes doivent utiliser HTTPS. Les tokens ne doivent jamais apparaître dans les logs. Le stockage local des identifiants sera choisi après vérification de l'état de maintenance des bibliothèques Android concernées.

## Auteurs

Iliass Toufga et Hafidi Khaoula — EMSI, Master 1.
