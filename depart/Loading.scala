// Étape 1 — charger : chaque ligne devient une vente, ou la raison de son rejet.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.
import java.time.LocalDate

object Loading {
  // 1.a Conversions sûres : aucune exception ne doit s'échapper
  def parseDate(text: String): Either[CsvError, LocalDate] = ???       // LocalDate.parse lève une exception
  def parseRegion(text: String): Either[CsvError, String] = ???        // l'écriture officielle (Cleaning)
  def parseQuantity(text: String): Either[CsvError, Int] = ???         // un entier strictement positif
  def parsePrice(text: String): Either[CsvError, Long] = ???           // un entier positif ou nul
  def parsePayment(text: String): Either[CsvError, Payment] = ???      // especes, carte, mobile_money

  // 1.b Une ligne (CsvFile.fields la découpe) : la vente, ou la PREMIÈRE erreur dans l'ordre
  //     nombre de champs, date, région, quantité, prix, paiement
  def parseLine(line: String): Either[CsvError, Transaction] = ???

  // 1.c Une ligne : la vente, ou TOUTES ses erreurs, dans le même ordre
  def validateAll(line: String): Either[List[CsvError], Transaction] = ???

  // 1.d (rejets, ventes valides), dans l'ordre des lignes ; les lignes égales à CsvFile.header sont ignorées
  def load(lines: Seq[String]): (Vector[CsvError], Vector[Transaction]) = ???

  // 1.d Le nom d'une cause : champs, date, région, quantité, prix, paiement
  def causeName(error: CsvError): String = ???

  def rejectsByCause(errors: Seq[CsvError]): Map[String, Int] = ???
}
