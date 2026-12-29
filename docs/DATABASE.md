# Modèle de données — MIZAN

**Auteurs : Iliass Toufga et Hafidi Khaoula**

Ce document prépare la conception du schéma local Room et du schéma PostgreSQL. Le modèle définitif sera établi après validation des règles métier.

## Entités candidates

- **User** : identité et rattachement au commerçant.
- **Product** : nom, SKU, prix de vente, coût, quantité, seuil d'alerte, statut.
- **Sale** : date, total, moyen de paiement, référence de synchronisation.
- **SaleItem** : produit, quantité vendue, prix appliqué au moment de la vente.
- **SyncOperation** : opération locale en attente, tentatives et statut.

## Relations envisagées

- Une vente possède une ou plusieurs lignes de vente.
- Une ligne de vente référence un produit, mais conserve le prix historique appliqué.
- Une opération de synchronisation référence une entité locale et une action.
- Les données métier sont isolées par commerçant/utilisateur côté serveur.

## Points à décider

- Quantités entières ou fractionnaires.
- Devise et précision monétaire.
- Gestion des remises et taxes.
- Suppression logique ou physique des produits.
- Règles de stock lors d'une vente annulée.
- Identifiants locaux UUID et identifiants distants.
- Stratégie de migration Room.
- Politique de résolution des modifications concurrentes.

Les montants ne doivent pas être calculés avec des nombres flottants binaires. Utiliser un type décimal adapté côté backend et une représentation monétaire sûre côté Android.
