# Sécurité — principes initiaux

**Auteurs : Iliass Toufga et Hafidi Khaoula**

## Principes

- Ne jamais intégrer de secret serveur, clé privée ou mot de passe dans l'APK.
- Ne jamais committer `.env`, tokens, keystores ou fichiers de signature.
- Utiliser HTTPS pour tout environnement distant.
- Transmettre le JWT dans l'en-tête Authorization, jamais dans l'URL.
- Ne pas journaliser les tokens ni les données commerciales sensibles.
- Valider les entrées côté serveur, même si le client réalise une validation UX.
- Limiter les permissions Android au strict nécessaire.
- Appliquer une politique d'accès par commerçant côté backend.

## Stockage des identifiants

Le choix du stockage sécurisé du token sera arrêté au jalon Android après vérification de l'état de maintenance et de compatibilité des bibliothèques disponibles. Ne pas figer une dépendance dépréciée sans validation.

## Réseau

- HTTPS en production.
- Timeouts raisonnables et erreurs réseau contrôlées.
- Pas de retry aveugle pour les opérations non idempotentes.
- Ne pas désactiver la validation TLS en production.

## Contrôle avant livraison

- Recherche de secrets dans l'historique Git.
- Vérification des permissions du Manifest.
- Vérification des logs et messages d'erreur.
- Vérification de la séparation des données entre comptes.
- Vérification des règles d'autorisation côté serveur.
