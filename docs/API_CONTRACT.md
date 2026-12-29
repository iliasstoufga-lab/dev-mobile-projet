# Contrat API initial — MIZAN

**Auteurs du projet : Iliass Toufga et Hafidi Khaoula**

> Document de conception uniquement. Les routes ci-dessous sont proposées et ne sont pas encore implémentées. Le contrat définitif devra être aligné sur OpenAPI et les schémas Pydantic du backend.

## Base URL proposée

- Émulateur Android : `http://10.0.2.2:8000/api/v1` en développement local uniquement.
- Environnement distant : HTTPS obligatoire.

## Routes candidates

| Méthode | Route proposée | Usage |
|---|---|---|
| POST | `/auth/login` | Ouvrir une session |
| POST | `/auth/refresh` | Renouveler un token si mécanisme retenu |
| GET | `/products` | Lister/rechercher les produits |
| POST | `/products` | Créer un produit |
| GET | `/products/{id}` | Consulter un produit |
| PUT | `/products/{id}` | Modifier un produit |
| DELETE | `/products/{id}` | Supprimer/désactiver un produit |
| GET | `/sales` | Historique des ventes |
| POST | `/sales` | Enregistrer une vente |
| GET | `/dashboard/summary` | Indicateurs du tableau de bord |

## Exemple de produit (illustratif)

```json
{
  "id": "00000000-0000-0000-0000-000000000001",
  "name": "Café moulu 250 g",
  "sku": "CAF-250",
  "unit_price": "32.50",
  "cost_price": "24.00",
  "stock_quantity": 18,
  "low_stock_threshold": 5,
  "is_active": true
}
```

Les identifiants et valeurs sont fictifs. Les montants devraient être transportés sous forme décimale (chaîne) afin d'éviter les imprécisions binaires des nombres flottants.

## Vente et idempotence

Une création de vente peut inclure une référence client stable, par exemple `client_reference`. Le backend devra garantir l'unicité de cette référence par commerçant afin d'empêcher les doublons lors d'une reprise réseau. Tant que cette garantie n'existe pas, l'application ne doit pas réessayer aveuglément un POST de vente.

## Erreurs proposées

Format cible :

```json
{
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Les données envoyées sont invalides.",
    "details": {}
  }
}
```

Codes à gérer : 400 validation, 401 authentification, 403 autorisation, 404 ressource absente, 409 conflit, 422 validation sémantique, 429 limitation, 5xx erreur serveur.

## Intégration Volley

Un composant central traduira les erreurs Volley en erreurs métier exploitables par le ViewModel. Les messages techniques bruts ne doivent pas être affichés directement à l'utilisateur.

## Validation requise avant implémentation

1. Schémas de requête et réponse définitifs.
2. Authentification, expiration et révocation des tokens.
3. Pagination, tri et filtrage.
4. Politique d'idempotence des ventes.
5. Gestion des conflits et synchronisation offline.
6. Codes HTTP réellement renvoyés par le backend.
