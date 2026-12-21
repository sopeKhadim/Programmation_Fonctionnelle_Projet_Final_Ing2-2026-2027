// Étape 3.b et 3.c — chaque indicateur décrit par ses trois ingrédients : zero, add, combine.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
// Les indicateurs sont des def (et non des val) : un ??? dans une val ferait échouer tout l'objet.

object Indicators {
  // Fusionner deux Map de sommes : les sommes d'une même clé s'additionnent
  def mergeSums[K](a: Map[K, Long], b: Map[K, Long]): Map[K, Long] = ???

  def totalRevenue: Aggregation[Transaction, Long] = ???
  def revenueBy[K](key: Transaction => K): Aggregation[Transaction, Map[K, Long]] = ???

  // Le panier moyen : état partiel (somme des montants, nombre de ventes)
  def basket: Aggregation[Transaction, (Long, Long)] = ???
  def basketValue(state: (Long, Long)): Option[Double] = ???

  // Les clients distincts : quel état partiel ? (son size doit être le nombre de clients distincts)
  def clients: Aggregation[Transaction, Set[String]] = ???

  // 3.c L'écart type des montants : état partiel (nombre de ventes, somme, somme des carrés), en entiers
  def spread: Aggregation[Transaction, (Long, Long, Long)] = ???
  def stdDev(state: (Long, Long, Long)): Option[Double] = ???               // None sans vente
}
