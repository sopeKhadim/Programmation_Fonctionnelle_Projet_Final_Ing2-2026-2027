// FOURNI — une agrégation décrite par ses trois ingrédients (chapitre 5, section 5.2).

/** zero : la valeur initiale ; add : ajouter un élément dans une partition ;
  * combine : réunir les résultats partiels de deux partitions. */
final case class Aggregation[A, B](zero: B, add: (B, A) => B, combine: (B, B) => B)

object Aggregation {
  /** Exécution séquentielle, partition par partition : la référence. */
  def run[A, B](parts: Vector[Vector[A]], agg: Aggregation[A, B]): B =
    parts.map(p => p.foldLeft(agg.zero)(agg.add)).foldLeft(agg.zero)(agg.combine)
}
