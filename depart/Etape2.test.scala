// Étape 2 — nettoyer et analyser en séquentiel.
import Datasets.date

class CleaningSuite extends munit.FunSuite {
  import Cleaning._
  test("2.a normalizeName : casse, accents, traits d'union, espaces") {
    assertEquals(normalizeName("  SAINT-Louis "), "saint louis")
    assertEquals(normalizeName("Thiès"), "thies")
    assertEquals(normalizeName("saint   louis"), "saint louis")
    assertEquals(normalizeName("KÉDOUGOU"), "kedougou")
    assertEquals(normalizeName(""), "")
  }

  test("2.a canonicalRegion : l'écriture officielle, ou None") {
    assertEquals(List("dakar", " Thies ", "SÉDHIOU", "Saint Louis", "Kédougou").map(canonicalRegion),
      List(Some("Dakar"), Some("Thiès"), Some("Sédhiou"), Some("Saint-Louis"), Some("Kédougou")))
    assertEquals(List("Gambie", "", "Dak").map(canonicalRegion), List(None, None, None))
    assertEquals(Regions.official.map(canonicalRegion), Regions.official.map(r => Option(r)))
  }
}

class AnalysisSuite extends munit.FunSuite {
  import Analysis._
  test("2.c longestGrowthStreak : la plus longue suite strictement croissante") {
    assertEquals(longestGrowthStreak(Nil), 0)
    assertEquals(longestGrowthStreak(List(5)), 1)
    assertEquals(longestGrowthStreak(List(1, 2, 3, 2, 5)), 3)
    assertEquals(longestGrowthStreak(List(3, 3, 3)), 1)
    assertEquals(longestGrowthStreak(List(9, 1, 2, 3, 4)), 4)
  }

  test("2.c longestGrowthStreak : un million de valeurs, sans débordement de pile") {
    assertEquals(longestGrowthStreak(List.range(0L, 1000000L)), 1000000)
  }

  test("2.b indicateurs sur un journal vide") {
    assertEquals(averageBasket(Vector()), None)
    assertEquals((totalRevenue(Vector()), distinctClients(Vector()), topProducts(Vector(), 3)), (0L, 0, Vector[(String, Long)]()))
    assertEquals(revenueByRegion(Vector()), Map[String, Long]())
  }
}

abstract class AnalysisChecks(name: String, ds: => Dataset) extends munit.FunSuite {
  import Analysis._
  def e: Expected = ds.expected

  test(s"2.b chiffre d'affaires ($name) : total, par région, par catégorie, par mois") {
    assertEquals(totalRevenue(ds.sales), e.revenue)
    assertEquals(revenueByRegion(ds.sales), e.byRegion)
    assertEquals(revenueByCategory(ds.sales), e.byCategory)
    assertEquals(revenueByMonth(ds.sales), e.byMonth)
    assertEquals(revenueBy(ds.sales)(t => t.payment).values.sum, e.revenue)
  }

  test(s"2.b panier moyen, clients distincts, meilleurs produits ($name)") {
    assertEqualsDouble(averageBasket(ds.sales).getOrElse(-1.0), e.basket, 1e-6)
    assertEquals(distinctClients(ds.sales), e.clients)
    assertEquals(topProducts(ds.sales, 5), e.topProducts)
    assertEquals(topProducts(ds.sales, 2), e.topProducts.take(2))
  }

  test(s"2.b salesOf ($name) : une région écrite autrement, une période, dans l'ordre") {
    val found = salesOf(ds.sales, e.queryRegion, date(e.queryFrom), date(e.queryTo))
    assertEquals((found.size, found.map(_.amount).sum, found.headOption.map(_.id).getOrElse("")),
      (e.queryCount, e.querySum, e.queryFirstId))
    assertEquals(found, found.sortBy(t => (t.date.toEpochDay, t.id)))
    assertEquals(salesOf(ds.sales, "Gambie", date(e.queryFrom), date(e.queryTo)), Vector[Transaction]())
  }

  test(s"2.c dailyRevenue et plus longue suite de jours en hausse ($name)") {
    val daily = dailyRevenue(ds.sales)
    assertEquals(daily.size, e.days)
    assertEquals(daily.map(_._1), daily.map(_._1).sortBy(_.toEpochDay))
    assertEquals(daily.map(_._2).sum, e.revenue)
    assertEquals(longestGrowthStreak(daily.map(_._2)), e.streak)
  }

  test(s"2.d firstAnomalies ($name) : les premières lignes invalides, sans tout lire") {
    var consumed = 0   // compteur du test : combien de lignes l'itérateur a-t-il fournies ?
    val counting = ds.lines.iterator.map { l => consumed += 1; l }
    val found = firstAnomalies(counting, e.anomalies.size).map { case (n, err) => (n, Loading.causeName(err)) }
    assertEquals(found, e.anomalies)
    assert(consumed <= e.anomalies.last._1 + 1, s"$consumed lignes lues pour une dernière anomalie à la ligne ${e.anomalies.last._1}")
    assertEquals(firstAnomalies(ds.lines.iterator, 0), Vector[(Int, CsvError)]())
  }
}

class AnalysisMiniSuite extends AnalysisChecks("petit fichier", Datasets.mini)
class AnalysisBigSuite extends AnalysisChecks("50 000 lignes", Datasets.big)
