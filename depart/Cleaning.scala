// Étape 2.a — nettoyer les noms de région par composition de petites fonctions pures.
// ??? n'est pas une erreur : c'est l'expression Scala « pas encore écrit ». Elle compile,
// mais lève NotImplementedError si on l'exécute. Remplacez chaque ??? par votre code.
// Vous pouvez ajouter des fonctions ; ne changez pas les signatures : les tests les utilisent.

object Cleaning {
  // Écrivez d'abord vos petites fonctions String => String (minuscules, traits d'union remplacés
  // par des espaces, espaces multiples réduits à un seul, espaces retirés aux deux bouts), puis
  // composez-les avec andThen. Regions.removeAccents est fournie.

  /** « SAINT-Louis » et «  saint  louis » ont la même forme normalisée : « saint louis ». */
  def normalizeName: String => String = ???

  /** L'écriture officielle de la région (Regions.official), ou None si elle est inconnue. */
  def canonicalRegion(raw: String): Option[String] = ???
}
