// Étape 2 — analyser en séquentiel : des fonctions pures sur des collections immuables.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import java.time.LocalDate

object Analysis {
  // 2.b Le chiffre d'affaires par clé : UNE fonction d'ordre supérieur, dont les trois suivantes sont des cas
  def revenueBy[K](sales: Vector[Transaction])(key: Transaction => K): Map[K, Long] = ???
  def revenueByRegion(sales: Vector[Transaction]): Map[String, Long] = ???
  def revenueByCategory(sales: Vector[Transaction]): Map[String, Long] = ???
  def revenueByMonth(sales: Vector[Transaction]): Map[Int, Long] = ???      // mois de 1 à 12

  def totalRevenue(sales: Vector[Transaction]): Long = ???
  def averageBasket(sales: Vector[Transaction]): Option[Double] = ???        // None sans vente
  def distinctClients(sales: Vector[Transaction]): Int = ???

  // Les n produits au plus fort chiffre d'affaires, du plus fort au plus faible ; à égalité, ordre alphabétique
  def topProducts(sales: Vector[Transaction], n: Int): Vector[(String, Long)] = ???

  // Les ventes d'une région (écrite n'importe comment) entre deux dates incluses, triées par date puis identifiant
  def salesOf(sales: Vector[Transaction], region: String, from: LocalDate, to: LocalDate): Vector[Transaction] = ???

  // 2.c Le chiffre d'affaires de chaque jour de vente, dans l'ordre des dates
  def dailyRevenue(sales: Vector[Transaction]): List[(LocalDate, Long)] = ???

  // 2.c La longueur de la plus longue suite de valeurs consécutives strictement croissantes.
  //     Récursive terminale (@tailrec), par filtrage par motif sur la liste.
  def longestGrowthStreak(values: List[Long]): Int = ???

  // 2.d Les n premières lignes invalides, avec leur numéro (l'en-tête est la ligne 1).
  //     L'itérateur ne doit être consommé que jusqu'à la n-ième anomalie.
  def firstAnomalies(lines: Iterator[String], n: Int): Vector[(Int, CsvError)] = ???
}
