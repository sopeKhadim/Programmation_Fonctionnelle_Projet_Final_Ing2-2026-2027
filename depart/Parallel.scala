// Étape 3 — partitionner, puis exécuter une agrégation en parallèle.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import scala.collection.parallel.CollectionConverters._
import scala.concurrent.{Await, ExecutionContext, Future}
import scala.concurrent.duration.Duration

object Partitioning {
  // 3.a min(n, taille) blocs non vides, dans l'ordre, dont les tailles diffèrent d'au plus 1 (votre TP5)
  def blocks[A](xs: Vector[A], n: Int): Vector[Vector[A]] = ???

  // 3.a Les ventes de chaque région
  def byRegion(sales: Vector[Transaction]): Map[String, Vector[Transaction]] = ???
}

object Parallel {
  // 3.d Une tâche (Future) par partition, puis la combinaison des résultats partiels
  def runWithFutures[A, B](parts: Vector[Vector[A]], agg: Aggregation[A, B])
                          (implicit ec: ExecutionContext): Future[B] = ???

  // 3.d La même chose avec une collection parallèle (.par)
  def runPar[A, B](parts: Vector[Vector[A]], agg: Aggregation[A, B]): B = ???
}

object Race {
  // 3.e ⚠ CONTRE-EXEMPLE à écrire : un total partagé (une var), modifié par une tâche par partition.
  //     Aucun test : le résultat change à chaque exécution. Montrez-le dans le rapport.
  def revenueShared(parts: Vector[Vector[Transaction]])(implicit ec: ExecutionContext): Long = ???

  // 3.e Le même total, sans état partagé
  def revenueSafe(parts: Vector[Vector[Transaction]])(implicit ec: ExecutionContext): Future[Long] = ???
}
