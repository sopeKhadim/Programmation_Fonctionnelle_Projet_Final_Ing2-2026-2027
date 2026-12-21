// FOURNI — ne pas modifier. Les régions officielles, et le retrait des accents.
import java.text.Normalizer

object Regions {
  /** Les 14 régions du Sénégal, dans leur écriture officielle. */
  val official: Vector[String] = Vector("Dakar", "Thiès", "Diourbel", "Kaolack", "Saint-Louis",
    "Louga", "Tambacounda", "Fatick", "Ziguinchor", "Kolda", "Kaffrine", "Matam", "Sédhiou", "Kédougou")

  /** Retire les accents : « Thiès » devient « Thies », « Sédhiou » devient « Sedhiou ». */
  val removeAccents: String => String =
    s => Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "")
}
