// Étape 4.c — le traitement complet, décrit comme un graphe de tâches puis exécuté avec Dag.run.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import scala.concurrent.{ExecutionContext, Future}

/** Ce qu'une tâche peut rendre. À VOUS de concevoir ce type somme : un cas par sorte de résultat
  * (les ventes chargées, des sommes par clé, un classement, le résumé final…). */
sealed trait Value

object Pipeline {
  // Votre graphe : charger, partitionner, calculer les indicateurs du résumé, assembler le résumé.
  // Un niveau au moins doit contenir plusieurs tâches.
  def dag: Map[String, Set[String]] = ???

  // Une fonction par tâche du graphe
  def tasks(lines: Vector[String]): Map[String, Map[String, Value] => Value] = ???

  // Le résumé du traitement (Summary, fourni ; topProducts : les 5 premiers), ou l'erreur du graphe
  def run(lines: Vector[String])(implicit ec: ExecutionContext): Future[Either[DagError, Summary]] = ???
}
