# Projet final — Analyse fonctionnelle, parallèle et distribuée des ventes

Cours **Programmation Fonctionnelle** · Ing2 · Département Informatique, Institut Polytechnique de Saint-Louis (IPSL) · Djibril Mboup

Projet **en binôme**. Un seul programme, construit en six étapes, répond aux questions de la direction commerciale d'une chaîne de magasins : d'abord sur un cœur, puis sur plusieurs, puis à la manière d'un système distribué. Chaque étape mobilise un chapitre du cours.

L'énoncé complet est dans [`enonce_projet.pdf`](enonce_projet.pdf). Ce fichier n'en est qu'un résumé : en cas de doute, l'énoncé fait foi.

## Calendrier

| Étape | Contenu | Après | À montrer |
|---|---|---|---|
| 1 | Charger : les erreurs sont des valeurs | chapitre 4 | jalon 1 : séance du TP5 |
| 2 | Nettoyer et analyser en séquentiel | chapitre 4 | jalon 1 |
| 3 | Paralléliser et mesurer | chapitre 5 | jalon 2 : séance du TP6 |
| 4 | Orchestrer : un graphe de tâches | chapitre 5 | jalon 2 |
| 5 | Distribuer : MapReduce, puis Spark | chapitre 6 | rendu final |
| 6 | Problème nouveau : produits achetés ensemble | chapitre 6 | rendu final |

- **Rendu final :** le **21 janvier 2027**.
- **Soutenance :** le **samedi 23 janvier 2027**, 15 minutes par binôme.

## Contenu du dossier

```
projet_final/
├── enonce_projet.pdf    énoncé du projet (source : enonce_projet.tex)
├── depart/              projet Scala CLI à compléter : votre point de départ
│   ├── *.scala          fichiers à compléter (les ??? sont à remplacer)
│   ├── *.test.scala     les 61 tests visibles
│   ├── RAPPORT.md       modèle du rapport
│   ├── README.md        modèle du README de votre dépôt
│   └── .gitignore       exclut les fichiers produits par Scala CLI et les éditeurs
└── fourni/              fichiers fournis d'origine (à ne pas modifier)
```

Les jeux de données sont dans le dossier [`donnees/`](../donnees) du cours (voir `donnees/LISEZMOI.md`).

## Démarrer

1. Installez Scala CLI et le JDK 17 (voir `commun/guide_installation.pdf`).
2. Générez vos données, depuis `donnees/`, avec la graine reçue par votre binôme :

   ```bash
   scala-cli run generer_transactions.scala -- 50000 0.01 ventes_binome.csv VOTRE_GRAINE
   ```

   ```bash
   scala-cli run generer_transactions.scala -- 2000000 0.01 transactions_2M.csv
   ```

3. Lancez les tests depuis `depart/` : les 61 tests échouent au départ, puis passent un à un.

   ```bash
   scala-cli test .
   ```

## Rendu sur GitHub

Le binôme partage, dans **un même dépôt GitHub**, au plus tard le 21 janvier 2027 :

- **le code source**, à la racine du dépôt : votre code, les tests fournis, et vos propres tests dans `Binome.test.scala` ;
- **`RAPPORT.md`** complété, six pages au plus ;
- **`README.md`** complété : les noms du binôme, votre graine, les commandes pour lancer les tests et le programme, le rôle de chaque fichier.

Faites du dossier `depart/` votre dépôt : il contient déjà les modèles et le `.gitignore`. Communiquez le lien du dépôt à l'enseignant.

## Travail personnel et utilisation de l'IA

Le travail est personnel au binôme : vous pouvez discuter des idées avec d'autres binômes, mais le code et le rapport sont les vôtres.

Le projet sert à **pratiquer les compétences acquises en cours**. **Une utilisation excessive de l'IA diminue les points du binôme.** Chacun doit pouvoir expliquer, sans aide, chaque ligne du code et chaque réponse du rapport : la soutenance le vérifie.

## Évaluation (100 points)

| Critère | Points |
|---|---|
| Exactitude : tests de recette, visibles et cachés | 25 |
| Qualité fonctionnelle : pureté, immutabilité, erreurs comme valeurs, composition, lisibilité | 20 |
| Parallélisme : propriétés justifiées, résultats indépendants du découpage, mesures interprétées | 15 |
| Graphe de tâches : niveaux, exécuteur, type `Value` | 10 |
| Distribution : MapReduce, Spark, lecture des étapes | 10 |
| Problème nouveau | 5 |
| Rapport | 5 |
| Soutenance (note individuelle) | 10 |
