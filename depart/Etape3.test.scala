// Étape 3 — paralléliser.
import scala.concurrent.Await
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.Duration

class PartitioningSuite extends munit.FunSuite {
  import Partitioning._
  test("3.a blocks : des blocs non vides, dans l'ordre, de tailles voisines") {
    assertEquals(blocks(Vector(1, 2, 3, 4, 5, 6, 7), 3), Vector(Vector(1, 2, 3), Vector(4, 5), Vector(6, 7)))
    assertEquals(blocks(Vector(1, 2), 5), Vector(Vector(1), Vector(2)))
    assertEquals(blocks(Vector[Int](), 3), Vector[Vector[Int]]())
    assertEquals(blocks((1 to 100).toVector, 16).flatten, (1 to 100).toVector)
  }

  test("3.a byRegion : chaque vente dans la partition de sa région") {
    val parts = byRegion(Datasets.big.sales)
    assertEquals(parts.keySet, Regions.official.toSet)
    assertEquals(parts.values.map(_.size).sum, Expected50k.valid)
    assert(parts.forall { case (r, sales) => sales.forall(_.region == r) })
  }
}

abstract class ParallelChecks(name: String, ds: => Dataset) extends munit.FunSuite {
  import Indicators._
  def e: Expected = ds.expected
  def sameForAllSplits[B](agg: => Aggregation[Transaction, B], expected: B)(implicit loc: munit.Location): Unit =
    ds.splits.foreach { case (split, parts) => assertEquals(Aggregation.run(parts, agg), expected, split) }

  test(s"3.b totalRevenue et revenueBy ($name) : quel que soit le découpage") {
    sameForAllSplits(totalRevenue, e.revenue)
    sameForAllSplits(revenueBy(t => t.region), e.byRegion)
    sameForAllSplits(revenueBy(t => t.date.getMonthValue), e.byMonth)
  }

  test(s"3.b basket et clients ($name) : quel que soit le découpage") {
    sameForAllSplits(basket, (e.revenue, e.valid.toLong))
    assertEqualsDouble(basketValue((e.revenue, e.valid.toLong)).getOrElse(-1.0), e.basket, 1e-6)
    assertEquals(Aggregation.run(ds.splits(2)._2, clients).size, e.clients)
    assertEquals(Aggregation.run(ds.splits(3)._2, clients).size, e.clients)
  }

  test(s"3.c spread et stdDev ($name) : l'écart type, quel que soit le découpage") {
    sameForAllSplits(spread, e.spread)
    assertEqualsDouble(stdDev(e.spread).getOrElse(-1.0), e.stdDev, 1e-4)
  }

  test(s"3.d runWithFutures et runPar ($name) : mêmes résultats que la référence séquentielle") {
    ds.splits.foreach { case (split, parts) =>
      assertEquals(Await.result(Parallel.runWithFutures(parts, revenueBy(t => t.category)), Duration.Inf), e.byCategory, split)
      assertEquals(Parallel.runPar(parts, spread), e.spread, split)
    }
  }

  test(s"3.e revenueSafe ($name) : le total exact, à chaque exécution") {
    val parts = ds.splits(2)._2
    assertEquals((1 to 10).map(_ => Await.result(Race.revenueSafe(parts), Duration.Inf)).toSet, Set(e.revenue))
  }
}

class ParallelSuite extends munit.FunSuite {
  import Indicators._
  test("3.b mergeSums ; valeurs sur un journal vide") {
    assertEquals(mergeSums(Map("a" -> 1L, "b" -> 2L), Map("b" -> 10L, "c" -> 5L)), Map("a" -> 1L, "b" -> 12L, "c" -> 5L))
    assertEquals(basketValue((0L, 0L)), None)
    assertEquals(stdDev((0L, 0L, 0L)), None)
    assertEquals(stdDev((2L, 10L, 50L)), Some(0.0))
    assertEquals(Await.result(Parallel.runWithFutures(Vector[Vector[Transaction]](), totalRevenue), Duration.Inf), 0L)
  }
}

class ParallelMiniSuite extends ParallelChecks("petit fichier", Datasets.mini)
class ParallelBigSuite extends ParallelChecks("50 000 lignes", Datasets.big)
