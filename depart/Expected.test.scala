// Les valeurs attendues d'un jeu de données, et les jeux de données des tests.
import java.time.LocalDate

trait Expected {
  def file: String
  def dataLines: Int
  def valid: Int
  def rejects: Int
  def rejectsByCause: Map[String, Int]
  def multiErrorLines: Int
  def anomalies: Vector[(Int, String)]
  def revenue: Long
  def byRegion: Map[String, Long]
  def byCategory: Map[String, Long]
  def byMonth: Map[Int, Long]
  def basket: Double
  def clients: Int
  def topProducts: Vector[(String, Long)]
  def queryRegion: String
  def queryFrom: String
  def queryTo: String
  def queryCount: Int
  def querySum: Long
  def queryFirstId: String
  def days: Int
  def streak: Int
  def spread: (Long, Long, Long)
  def stdDev: Double
  def exchangedCombined4: Int
  def pairCount: Int
  def topPairs: Vector[((String, String), Int)]
}

/** Un jeu de données : ses lignes, chargées une seule fois avec VOTRE Loading.load. */
final class Dataset(val expected: Expected, path: => String) {
  lazy val lines: Vector[String] = CsvFile.readLines(path)
  lazy val loaded: (Vector[CsvError], Vector[Transaction]) = Loading.load(lines)
  def rejects: Vector[CsvError] = loaded._1
  def sales: Vector[Transaction] = loaded._2
  /** Quatre découpages : le résultat d'une agrégation ne doit pas en dépendre. */
  lazy val splits: List[(String, Vector[Vector[Transaction]])] = List(
    "1 partition" -> Vector(sales),
    "7 blocs" -> Partitioning.blocks(sales, 7),
    "16 blocs" -> Partitioning.blocks(sales, 16),
    "par région, plus une partition vide" -> (Partitioning.byRegion(sales).values.toVector :+ Vector()))
}

object Datasets {
  lazy val mini = new Dataset(ExpectedMini, CsvFile.dataFile(ExpectedMini.file))
  lazy val big = new Dataset(Expected50k, CsvFile.dataFile(Expected50k.file))
  def date(text: String): LocalDate = LocalDate.parse(text)
}

/** Un seul contexte Spark pour tous les tests. */
object TestSpark {
  lazy val sc = SparkLocal.context("tests du projet")
}
