// Étape 4.a et 4.b — un graphe de tâches : ses niveaux, puis son exécution niveau par niveau.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import scala.concurrent.{ExecutionContext, Future}

object Dag {
  // 4.a dag : pour chaque tâche, les tâches dont elle a besoin. Les niveaux, ou l'erreur :
  //     UnknownDependency si une tâche a besoin d'une tâche absente du graphe ;
  //     Cycle(tâches restantes) s'il reste des tâches et qu'aucune n'est prête.
  def levels(dag: Map[String, Set[String]]): Either[DagError, List[Set[String]]] = ???

  // 4.b Exécute les tâches niveau par niveau ; les tâches d'un niveau s'exécutent EN MÊME TEMPS.
  //     Chaque tâche reçoit les résultats des tâches dont elle a besoin (et seulement ceux-là).
  //     MissingTask si une tâche du graphe n'a pas de fonction ; sinon l'erreur de levels.
  def run[A](dag: Map[String, Set[String]], tasks: Map[String, Map[String, A] => A])
            (implicit ec: ExecutionContext): Future[Either[DagError, Map[String, A]]] = ???
}
