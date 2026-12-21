// Étape 5 — distribuer : MapReduce, puis Spark en mode local.

abstract class DistributedChecks(name: String, ds: => Dataset, path: => String) extends munit.FunSuite {
  def e: Expected = ds.expected
  lazy val rdd = SparkJobs.load(TestSpark.sc.textFile(path, 4))

  test(s"5.a revenueByCategoryMR ($name) : quel que soit le découpage, avec ou sans agrégation locale") {
    for ((split, parts) <- ds.splits; r <- List(1, 3); local <- List(true, false))
      assertEquals(Distributed.revenueByCategoryMR(parts, r, local), e.byCategory, s"$split, $r réducteurs")
  }

  test(s"5.a exchangedPairs ($name) : une paire par vente, ou une par catégorie et par partition") {
    val parts = Partitioning.blocks(ds.sales, 4)
    assertEquals(Distributed.exchangedPairs(parts, localCombine = false), e.valid)
    assertEquals(Distributed.exchangedPairs(parts, localCombine = true), e.exchangedCombined4)
  }

  test(s"5.b Spark ($name) : load, puis chiffre d'affaires par région et par catégorie") {
    assertEquals(rdd.count(), e.valid.toLong)
    assertEquals(SparkJobs.revenueBy(rdd)(t => t.region).collect().toMap, e.byRegion)
    assertEquals(SparkJobs.revenueBy(rdd)(t => t.category).collect().toMap, e.byCategory)
  }

  test(s"5.b Spark ($name) : panier moyen, clients distincts, meilleurs produits") {
    assertEqualsDouble(SparkJobs.averageBasket(rdd).getOrElse(-1.0), e.basket, 1e-6)
    assertEquals(SparkJobs.distinctClients(rdd), e.clients.toLong)
    assertEquals(SparkJobs.topProducts(rdd, 5), e.topProducts)
  }
}

class DistributedMiniSuite extends DistributedChecks("petit fichier", Datasets.mini, CsvFile.dataFile(ExpectedMini.file))
class DistributedBigSuite extends DistributedChecks("50 000 lignes", Datasets.big, CsvFile.dataFile(Expected50k.file))
