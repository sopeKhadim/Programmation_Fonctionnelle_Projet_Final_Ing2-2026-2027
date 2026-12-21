// FOURNI — ne pas modifier. Lecture des fichiers du dossier donnees/ (le bord impur du projet).
import java.nio.file.{Files, Paths}
import scala.io.Source

object CsvFile {
  /** La première ligne de chaque fichier de ventes. */
  val header = "id,date,region,client,produit,categorie,quantite,prix_unitaire,paiement"

  /** Les champs d'une ligne. Les champs vides en fin de ligne sont gardés. */
  def fields(line: String): Vector[String] = line.split(",", -1).toVector

  /** Toutes les lignes d'un fichier, en mémoire (effet : lecture du disque). */
  def readLines(path: String): Vector[String] = {
    val source = Source.fromFile(path, "UTF-8")
    try source.getLines().toVector
    finally source.close()
  }

  /** Applique f à l'itérateur des lignes, puis ferme le fichier. Les lignes ne sont lues
    * qu'à la demande : f doit avoir consommé ce dont elle a besoin avant de rendre son résultat. */
  def withLines[A](path: String)(f: Iterator[String] => A): A = {
    val source = Source.fromFile(path, "UTF-8")
    try f(source.getLines())
    finally source.close()
  }

  /** Chemin de donnees/<name>, cherché en remontant depuis le dossier courant. */
  def dataFile(name: String): String =
    Iterator
      .iterate(Option(Paths.get("").toAbsolutePath))(dir => dir.flatMap(d => Option(d.getParent)))
      .takeWhile(dir => dir.isDefined)
      .flatten
      .map(d => d.resolve("donnees").resolve(name))
      .find(p => Files.exists(p))
      .map(p => p.toString)
      .getOrElse(sys.error(s"donnees/$name introuvable : lancez scala-cli depuis le dossier du cours"))
}
