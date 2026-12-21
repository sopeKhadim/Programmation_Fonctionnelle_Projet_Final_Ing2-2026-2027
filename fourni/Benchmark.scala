// FOURNI — ne pas modifier. La mesure de l'étape 3.
// Lancement : scala-cli run . --main-class Benchmark -- transactions_2M.csv
import scala.concurrent.Await
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.Duration

object Benchmark {
  /** Exécute body 5 fois, affiche le meilleur temps, rend le premier résultat. */
  def best[A](label: String)(body: => A): A = {
    val t0 = System.nanoTime()
    val first = body
    val times = ((System.nanoTime() - t0) / 1e6) +: (2 to 5).map { _ =>
      val t = System.nanoTime(); body; (System.nanoTime() - t) / 1e6
    }
    println(f"  $label%-34s ${times.min}%7.0f ms")
    first
  }

  def main(args: Array[String]): Unit = {
    val name = args.headOption.getOrElse("transactions_2M.csv")
    val sales = Loading.load(CsvFile.readLines(CsvFile.dataFile(name)))._2
    println(s"$name : ${sales.size} ventes ; ${Runtime.getRuntime.availableProcessors} processeurs")
    val regions = Partitioning.byRegion(sales).values.toVector
    println(s"Partitions par région : ${regions.size} ; la plus grosse a ${regions.map(_.size).max} ventes, " +
      s"la plus petite ${regions.map(_.size).min}")
    for ((title, agg) <- List("Chiffre d'affaires par catégorie" -> Indicators.revenueBy(t => t.category),
                              "Chiffre d'affaires par client" -> Indicators.revenueBy(t => t.client))) {
      println(title + " (meilleur de 5 exécutions) :")
      val reference = best("séquentiel, 1 partition")(Aggregation.run(Vector(sales), agg))
      for (n <- List(2, 4, 8, 16)) {
        val parts = Partitioning.blocks(sales, n)
        val r = best(s"Future, $n blocs")(Await.result(Parallel.runWithFutures(parts, agg), Duration.Inf))
        assert(r == reference, "le découpage ne doit pas changer le résultat")
      }
      val byRegion = best(s"Future, ${regions.size} partitions par région")(
        Await.result(Parallel.runWithFutures(regions, agg), Duration.Inf))
      val par = best(".par, 16 blocs")(Parallel.runPar(Partitioning.blocks(sales, 16), agg))
      assert(byRegion == reference && par == reference)
    }
  }
}
