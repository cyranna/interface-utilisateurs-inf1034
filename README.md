# TP2 – Implémentation : LocationVoiture (JavaFX)

Deuxième partie du projet d'équipe du cours **INF1034 – Introduction aux interfaces utilisateurs** (UQTR, hiver 2025) :
réalisation en JavaFX de l'application conçue au TP1, puis évaluation de son utilisabilité auprès d'utilisateurs.

## 🚗 L'application
Application de bureau pour la gestion d'une agence de location de véhicules :
- **Inscription et connexion** des utilisateurs
- **Tableau de bord**
- **Gestion des véhicules** (catalogue, ajout, modification, suppression)
- **Réservations** (choix du véhicule, des dates et confirmation)

## 📁 Contenu
- `LocationVoiture/` : code source du projet (Maven)
- `rapport/Rapport_TP2_INF1034.pdf` : rapport (captures avant et après correctifs, questionnaires, analyse des tests et recommandations)
- `demo/demo_locationvoiture.mp4` : vidéo de démonstration (environ 6 minutes)

## 🧪 Tests d'utilisabilité
- **Test des 5 secondes** pour mesurer la première impression
- **Test du parcours complet** : inscription, catalogue, choix du véhicule, sélection des dates, confirmation
- Questionnaires en ligne (Google Forms), analyse des résultats et correctifs appuyés sur des principes d'ergonomie :
  affordance, charge cognitive, cohérence visuelle, prévention des erreurs, visibilité de l'état du système

## 🛠️ Technologies
Java 17 · JavaFX 17 (FXML, CSS) · ControlsFX · BootstrapFX · PostgreSQL (JDBC) · Maven · IntelliJ IDEA

## ▶️ Lancer le projet
1. Créer une base PostgreSQL nommée `location_voitures`.
2. Définir la variable d'environnement `DB_PASSWORD` avec le mot de passe de l'utilisateur `postgres`.
3. Depuis le dossier `LocationVoiture/`, lancer la commande `mvnw javafx:run`, ou exécuter `MainApp` dans IntelliJ.

## 🔐 Sécurité
- Pour cette version publique, le mot de passe de la base de données a été retiré du code. Il est maintenant lu dans une variable d'environnement, et `database.properties.example` sert de modèle de configuration.
- Les requêtes SQL utilisent des `PreparedStatement`, ce qui protège contre l'injection SQL.
- **Amélioration à prévoir :** les mots de passe des utilisateurs sont stockés en clair. Il faudrait les hacher (par exemple avec BCrypt) avant de les enregistrer.
