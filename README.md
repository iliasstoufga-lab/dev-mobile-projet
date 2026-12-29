# MIZAN — Smart Business Assistant

> Application Android native en Java pour la gestion des produits, du stock et des ventes des petits commerces.

**Projet académique :** Développement Mobile — Master 1, EMSI  
**Auteurs :** Iliass Toufga et Hafidi Khaoula  
**État :** MVP local en cours — les fonctions listées comme disponibles sont implémentées dans le code ; le build doit encore être confirmé par CI.

## Fonctionnalités présentes
- Application Android native en **Java**, interfaces XML et ViewBinding.
- Architecture MVVM : Activity → ViewModel → Repository → DAO Room.
- Tableau de bord : nombre de produits, valeur du stock et chiffre d'affaires enregistré.
- Ajout et suppression de produits.
- Enregistrement d'une vente à partir d'un produit existant.
- Décrémentation atomique du stock lors d'une vente ; une vente est refusée si le stock est insuffisant.
- Alerte visuelle lorsque le stock d'un produit est inférieur ou égal à 5 unités.
- Persistance locale Room et migration de base version 1 vers version 2.
- Interface française et affichage des deux auteurs.

## Stack
| Élément | Choix |
|---|---|
| Android | Java, XML, ViewBinding |
| UI | AppCompat, Material Components, RecyclerView |
| Architecture | MVVM |
| Stockage local | Room |
| Réseau | Volley déclaré, intégration API non encore branchée |
| Backend cible | FastAPI + PostgreSQL, non implémenté à ce stade |
| SDK | compile/target 35, min 24 |
| Build | Android Gradle Plugin 8.7.3, Java 17 |

Les versions ci-dessus sont celles déclarées dans les fichiers Gradle du dépôt. La compatibilité et le build doivent être confirmés par la pipeline CI et Android Studio.

## Ouvrir dans Android Studio
1. Installer Android Studio avec un JDK 17.
2. Cloner ou télécharger ce dépôt.
3. Ouvrir le dossier racine du projet.
4. Synchroniser Gradle et installer les composants SDK demandés.
5. Lancer la configuration **app** sur un émulateur ou un appareil Android API 24+.

## Structure principale
```
app/src/main/java/com/mizan/app/
  data/local/       Product, Sale, DAO, Room database
  data/repository/  ProductRepository, SalesRepository
  presentation/     MainActivity, ViewModels, RecyclerView adapter
app/src/main/res/   layouts XML, strings, theme
backend/            cadrage du backend futur
docs/               architecture, API, sécurité et tests
```

## Limites connues / prochaine étape
- Les ventes sont enregistrées localement ; aucun historique détaillé ni filtre par période n'est encore affiché.
- La modification d'un produit et la recherche ne sont pas encore intégrées.
- Volley est présent dans les dépendances mais aucune API distante n'est connectée.
- Authentification, synchronisation multi-appareils et backend FastAPI restent à développer.
- Les tests Room instrumentés et tests UI Espresso restent à compléter.
- Le build doit être vérifié dans GitHub Actions avant de considérer le jalon comme validé.

## Auteurs
- **Iliass Toufga**
- **Hafidi Khaoula**
