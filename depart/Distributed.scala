// Étape 5 — distribuer : MapReduce à la main (MapReduce.scala, fourni), puis Spark en mode local.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import org.apache.spark.rdd.RDD

object Distributed {
  // 5.a Le chiffre d'affaires par catégorie avec MapReduce.mapReduce
  def revenueByCategoryMR(parts: Vector[Vector[Transaction]], nReducers: Int,
                          localCombine: Boolean = true): Map[String, Long] = ???

  // 5.a Le nombre de paires envoyées au regroupement (MapReduce.exchangedPairs)
  def exchangedPairs(parts: Vector[Vector[Transaction]], localCombine: Boolean): Int = ???
}

object SparkJobs {
  // 5.b Les ventes valides ; réutilisez Loading.parseLine sans la modifier
  def load(lines: RDD[String]): RDD[Transaction] = ???

  def revenueBy(sales: RDD[Transaction])(key: Transaction => String): RDD[(String, Long)] = ???
  def averageBasket(sales: RDD[Transaction]): Option[Double] = ???           // None sans vente
  def distinctClients(sales: RDD[Transaction]): Long = ???
  def topProducts(sales: RDD[Transaction], n: Int): Vector[(String, Long)] = ???
}
