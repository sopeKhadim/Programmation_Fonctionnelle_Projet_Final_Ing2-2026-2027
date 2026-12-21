// Le bord impur du projet : lire le fichier, afficher le rapport. Aucun test : à vous de l'écrire.
// Lancement : scala-cli run . --main-class Main -- transactions_50k.csv
//
// À afficher : ventes valides et rejets par cause ; chiffre d'affaires total, par région, par catégorie
// et par mois ; panier moyen et écart type ; clients distincts ; 5 meilleurs produits ; plus longue suite
// de jours en hausse ; 10 paires de produits les plus achetées ensemble ; niveaux de votre graphe.
// Construisez le texte dans une fonction PURE (render), et n'affichez qu'ici.

object Main {
  def main(args: Array[String]): Unit = {
    val name = args.headOption.getOrElse("transactions_50k.csv")
    val lines = CsvFile.readLines(CsvFile.dataFile(name))
    println(s"$name : ${lines.size} lignes lues. Rapport à écrire.")
  }
}
