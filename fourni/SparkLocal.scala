// FOURNI — créer un contexte Spark en mode local (chapitre 6).
import org.apache.spark.{SparkConf, SparkContext}

object SparkLocal {
  /** Un pilote et ses exécutants dans ce processus, sur tous les cœurs (local[*]).
    * ui = true : interface web sur http://localhost:4040 tant que le contexte vit. */
  def context(appName: String, ui: Boolean = false): SparkContext = {
    val conf = new SparkConf()
      .setMaster("local[*]")
      .setAppName(appName)
      .set("spark.ui.enabled", ui.toString)
      .set("spark.ui.showConsoleProgress", "false")
    new SparkContext(conf)
  }
}
