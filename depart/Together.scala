// Étape 6 — problème nouveau : les produits achetés ensemble.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import scala.concurrent.{ExecutionContext, Future}

object Together {
  // 6.a Les paires (a, b) de produits différents d'un panier, avec a avant b dans l'ordre alphabétique
  def pairsOf(products: Set[String]): Set[(String, String)] = ???

  // 6.b Pour chaque paire de produits, le nombre de clients DISTINCTS qui les ont achetés le même jour.
  //     Un panier : les produits achetés par un client un jour donné, toutes régions confondues.
  def boughtTogether(sales: Vector[Transaction]): Map[(String, String), Int] = ???

  // 6.b Les n paires les plus fréquentes ; à égalité, dans l'ordre des paires
  def topPairs(counts: Map[(String, String), Int], n: Int): Vector[((String, String), Int)] = ???

  // 6.c Le même résultat, une tâche par partition, QUEL QUE SOIT le découpage. Quel état partiel ?
  def boughtTogetherPar(parts: Vector[Vector[Transaction]])
                       (implicit ec: ExecutionContext): Future[Map[(String, String), Int]] = ???

  // 6.d Le même résultat avec MapReduce.mapReduce. Quelle clé ? Un seul MapReduce suffit-il ?
  def boughtTogetherMR(parts: Vector[Vector[Transaction]], nReducers: Int): Map[(String, String), Int] = ???
}
