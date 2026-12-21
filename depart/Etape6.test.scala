// Étape 6 — problème nouveau : les produits achetés ensemble.
import scala.concurrent.Await
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.Duration

class TogetherSuite extends munit.FunSuite {
  import Together._
  test("6.a pairsOf : les paires d'un panier, dans l'ordre alphabétique") {
    assertEquals(pairsOf(Set("Riz", "Huile", "Sucre")), Set(("Huile", "Riz"), ("Huile", "Sucre"), ("Riz", "Sucre")))
    assertEquals(pairsOf(Set("Riz")), Set[(String, String)]())
  }

  test("6.b petit fichier : un panier peut être à cheval sur deux régions") {
    // C0012 achète du riz et de l'huile le 3 janvier à Dakar ; C0019, le 6 janvier, à Thiès ET à Saint-Louis
    assertEquals(boughtTogether(Datasets.mini.sales), Map(("Huile 5 L", "Riz 25 kg") -> 2))
    val byRegion = Partitioning.byRegion(Datasets.mini.sales).values.toVector
    assertEquals(Await.result(boughtTogetherPar(byRegion), Duration.Inf), Map(("Huile 5 L", "Riz 25 kg") -> 2))
    assertEquals(boughtTogetherMR(byRegion, 2), Map(("Huile 5 L", "Riz 25 kg") -> 2))
  }
}

abstract class TogetherChecks(name: String, ds: => Dataset) extends munit.FunSuite {
  import Together._
  def e: Expected = ds.expected

  test(s"6.b boughtTogether et topPairs ($name)") {
    val counts = boughtTogether(ds.sales)
    assertEquals(counts.size, e.pairCount)
    assertEquals(topPairs(counts, 5), e.topPairs)
  }

  test(s"6.c boughtTogetherPar ($name) : le même résultat, quel que soit le découpage") {
    val reference = boughtTogether(ds.sales)
    ds.splits.foreach { case (split, parts) =>
      assertEquals(Await.result(boughtTogetherPar(parts), Duration.Inf), reference, split)
    }
  }

  test(s"6.d boughtTogetherMR ($name) : le même résultat avec MapReduce") {
    val reference = boughtTogether(ds.sales)
    assertEquals(boughtTogetherMR(ds.splits(3)._2, 3), reference)
    assertEquals(boughtTogetherMR(ds.splits(1)._2, 1), reference)
  }
}

class TogetherBigSuite extends TogetherChecks("50 000 lignes", Datasets.big)
