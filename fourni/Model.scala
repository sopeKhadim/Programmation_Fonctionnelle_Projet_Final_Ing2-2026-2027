// FOURNI — ne pas modifier. Les types imposés du projet : les tests de recette les utilisent.
import java.time.LocalDate

// >>> projet_modele
/** Moyen de paiement : un type somme (chapitre 4). */
sealed trait Payment
object Payment {
  case object Cash extends Payment
  case object Card extends Payment
  case object MobileMoney extends Payment
}

/** Une vente : un type produit. Montants en francs CFA, entiers (Long). */
final case class Transaction(id: String, date: LocalDate, region: String,
                             client: String, product: String, category: String,
                             quantity: Int, unitPrice: Long, payment: Payment) {
  def amount: Long = quantity * unitPrice
}

/** Pourquoi une ligne du fichier est rejetée. */
sealed trait CsvError
object CsvError {
  final case class WrongFieldCount(count: Int) extends CsvError
  final case class InvalidDate(text: String) extends CsvError
  final case class UnknownRegion(text: String) extends CsvError
  final case class InvalidQuantity(text: String) extends CsvError
  final case class InvalidPrice(text: String) extends CsvError
  final case class UnknownPayment(text: String) extends CsvError
}
// <<<

// >>> projet_modele_dag
/** Pourquoi un graphe de tâches ne peut pas être exécuté (étape 4). */
sealed trait DagError
object DagError {
  /** Ces tâches s'attendent mutuellement, ou attendent une tâche bloquée. */
  final case class Cycle(tasks: Set[String]) extends DagError
  /** La tâche `task` a besoin de `dependency`, qui n'est pas dans le graphe. */
  final case class UnknownDependency(task: String, dependency: String) extends DagError
  /** La tâche `task` est dans le graphe, mais aucune fonction ne lui est associée. */
  final case class MissingTask(task: String) extends DagError
}

/** Le résumé que rend le traitement complet (étape 4). */
final case class Summary(sales: Int, rejects: Int, revenue: Long,
                         revenueByRegion: Map[String, Long],
                         revenueByCategory: Map[String, Long],
                         topProducts: Vector[(String, Long)])
// <<<
