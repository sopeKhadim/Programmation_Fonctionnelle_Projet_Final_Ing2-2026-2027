// Étape 4 — orchestrer : graphe de tâches, niveaux, exécution.
import scala.concurrent.Await
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.Duration
import DagError._

class DagSuite extends munit.FunSuite {
  val diamond: Map[String, Set[String]] = Map("a" -> Set(), "b" -> Set("a"), "c" -> Set("a"), "d" -> Set("b", "c"))

  test("4.a levels : les niveaux d'un graphe") {
    assertEquals(Dag.levels(diamond), Right(List(Set("a"), Set("b", "c"), Set("d"))))
    assertEquals(Dag.levels(Map()), Right(Nil))
    assertEquals(Dag.levels(Map("x" -> Set[String](), "y" -> Set[String]())), Right(List(Set("x", "y"))))
  }

  test("4.a levels : un cycle est une erreur, pas une exception") {
    assertEquals(Dag.levels(Map("a" -> Set("b"), "b" -> Set("a"), "c" -> Set[String]())), Left(Cycle(Set("a", "b"))))
  }

  test("4.a levels : une dépendance inconnue est une erreur") {
    assertEquals(Dag.levels(Map("a" -> Set[String](), "b" -> Set("a", "z"))), Left(UnknownDependency("b", "z")))
  }

  test("4.b run : chaque tâche reçoit les résultats de ses dépendances") {
    val tasks: Map[String, Map[String, Int] => Int] = Map(
      "a" -> (_ => 1), "b" -> (in => in("a") + 1), "c" -> (in => in("a") + 10), "d" -> (in => in("b") + in("c")))
    assertEquals(Await.result(Dag.run(diamond, tasks), Duration.Inf), Right(Map("a" -> 1, "b" -> 2, "c" -> 11, "d" -> 13)))
  }

  test("4.b run : sur un cycle, l'erreur est rendue comme une valeur") {
    val cyclic = Map("a" -> Set("b"), "b" -> Set("a"))
    val tasks: Map[String, Map[String, Int] => Int] = Map("a" -> (_ => 1), "b" -> (_ => 2))
    assertEquals(Await.result(Dag.run(cyclic, tasks), Duration.Inf), Left(Cycle(Set("a", "b"))))
  }
}

abstract class PipelineChecks(name: String, ds: => Dataset) extends munit.FunSuite {
  test(s"4.c Pipeline.run ($name) : le résumé du traitement complet") {
    val e = ds.expected
    assertEquals(Await.result(Pipeline.run(ds.lines), Duration.Inf),
      Right(Summary(e.valid, e.rejects, e.revenue, e.byRegion, e.byCategory, e.topProducts)))
  }
}

class PipelineSuite extends munit.FunSuite {
  test("4.c Pipeline.dag : un graphe valide, dont un niveau au moins a deux tâches") {
    val levels = Dag.levels(Pipeline.dag)
    assert(levels.isRight, levels.toString)
    assert(levels.exists(ls => ls.size >= 3 && ls.exists(_.size >= 2)), levels.toString)
    assertEquals(Pipeline.tasks(Vector()).keySet, Pipeline.dag.keySet)
  }
}

class PipelineMiniSuite extends PipelineChecks("petit fichier", Datasets.mini)
class PipelineBigSuite extends PipelineChecks("50 000 lignes", Datasets.big)
