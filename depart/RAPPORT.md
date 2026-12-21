# Rapport du projet — Analyse fonctionnelle, parallèle et distribuée des ventes

Binôme : …  et  …            Graine de notre jeu de données : …

Six pages au plus. Chaque affirmation s'appuie sur votre code ou sur une mesure.

## 1. Chargement (étape 1)

- Notre fichier : … ventes valides, … rejets. Rejets par cause : …
- Pourquoi `validateAll` ne peut pas s'écrire avec une for-compréhension.

## 2. Analyse séquentielle (étape 2)

- Les indicateurs de notre fichier (sortie de `Main`).
- La composition utilisée pour nettoyer les noms de région, et pourquoi cet ordre.
- `longestGrowthStreak` : pourquoi elle est récursive terminale.
- `firstAnomalies` : combien de lignes sont lues pour trouver les 10 premières anomalies, et pourquoi.

## 3. Parallélisme (étape 3)

| Indicateur | État partiel | zero | combine | Associative | Élément neutre | Commutative |
|---|---|---|---|---|---|---|
| chiffre d'affaires total | | | | | | |
| chiffre d'affaires par clé | | | | | | |
| panier moyen | | | | | | |
| clients distincts | | | | | | |
| écart type | | | | | | |

- La condition de course : cinq résultats obtenus avec `revenueShared`, et l'explication.
- Mesures (`Benchmark`), nombre de processeurs : …

| Exécution | CA par catégorie | CA par client |
|---|---|---|
| séquentiel | | |
| Future, 2 blocs | | |
| Future, 4 blocs | | |
| Future, 8 blocs | | |
| Future, 16 blocs | | |
| Future, par région | | |
| .par, 16 blocs | | |

- Interprétation : le gain est-il proportionnel ? Pourquoi le découpage par région est-il plus lent
  que 16 blocs ? Pourquoi le CA par client gagne-t-il moins que le CA par catégorie ?

## 4. Graphe de tâches (étape 4)

- Le dessin de notre graphe et ses niveaux.
- Notre type `Value` : ses cas, et ce qui se passe si une tâche reçoit une valeur inattendue.

## 5. Distribution (étape 5)

- Paires échangées avec et sans agrégation locale, pour 4 et 16 partitions ; explication.
- Spark : nombre d'étapes du calcul du CA par catégorie, où se trouve le regroupement, comparaison
  avec notre graphe de l'étape 4 (capture de l'onglet Stages).

## 6. Produits achetés ensemble (étape 6)

- Les 10 paires de notre fichier.
- Pourquoi compter les paires dans chaque partition, puis additionner, donne un résultat faux.
- Notre état partiel pour la version parallèle ; les clés de notre MapReduce.

## 7. Bilan

- Ce qui a été réutilisé sans modification d'une étape à l'autre, et pourquoi c'était possible.
- Répartition du travail dans le binôme.
