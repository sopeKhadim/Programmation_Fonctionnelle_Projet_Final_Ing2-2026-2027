// GÉNÉRÉ par projet_final/correction/valeurs_reference.py — ne pas modifier à la main.
object ExpectedMini extends Expected {
  val file = "transactions_mini.csv"
  val dataLines: Int = 12
  val valid: Int = 10
  val rejects: Int = 2
  val rejectsByCause: Map[String, Int] = Map("date" -> 1, "quantité" -> 1)
  val multiErrorLines: Int = 1
  val anomalies: Vector[(Int, String)] = Vector((10, "date"), (12, "quantité"))
  val revenue: Long = 232000
  val byRegion: Map[String, Long] = Map("Dakar" -> 112500, "Thiès" -> 80000, "Saint-Louis" -> 39500)
  val byCategory: Map[String, Long] = Map("Alimentation" -> 86000, "Téléphonie" -> 65000, "Électroménager" -> 18000, "Textile" -> 30000, "Hygiène" -> 9000, "Maison" -> 24000)
  val byMonth: Map[Int, Long] = Map(1 -> 232000)
  val basket: Double = 23200.0
  val clients: Int = 6
  val topProducts: Vector[(String, Long)] = Vector(("Téléphone A10", 65000), ("Riz 25 kg", 60000), ("Pagne wax", 30000), ("Huile 5 L", 26000), ("Chaise plastique", 24000))
  val queryRegion: String = " SAINT louis "
  val queryFrom: String = "2026-01-06"
  val queryTo: String = "2026-01-08"
  val queryCount: Int = 3
  val querySum: Long = 39500
  val queryFirstId: String = "T0000006"
  val days: Int = 5
  val streak: Int = 1
  val spread: (Long, Long, Long) = (10, 232000, 7878500000L)
  val stdDev: Double = 15799.050604387594
  val exchangedCombined4: Int = 8
  val pairCount: Int = 1
  val topPairs: Vector[((String, String), Int)] = Vector((("Huile 5 L", "Riz 25 kg"), 2))
}

object Expected50k extends Expected {
  val file = "transactions_50k.csv"
  val dataLines: Int = 50000
  val valid: Int = 49506
  val rejects: Int = 494
  val rejectsByCause: Map[String, Int] = Map("prix" -> 70, "champs" -> 59, "paiement" -> 80, "date" -> 138, "région" -> 69, "quantité" -> 78)
  val multiErrorLines: Int = 72
  val anomalies: Vector[(Int, String)] = Vector((57, "prix"), (77, "prix"), (112, "champs"))
  val revenue: Long = 912228900
  val byRegion: Map[String, Long] = Map("Saint-Louis" -> 62931000, "Dakar" -> 280865300, "Ziguinchor" -> 37308100, "Tambacounda" -> 48941000, "Kaffrine" -> 35813800, "Fatick" -> 34976700, "Thiès" -> 113555800, "Matam" -> 27518300, "Louga" -> 45968100, "Diourbel" -> 89778300, "Kaolack" -> 63396700, "Sédhiou" -> 24838600, "Kolda" -> 36669100, "Kédougou" -> 9668100)
  val byCategory: Map[String, Long] = Map("Téléphonie" -> 175175000, "Hygiène" -> 54041400, "Électroménager" -> 143861000, "Alimentation" -> 340048500, "Textile" -> 139992500, "Maison" -> 59110500)
  val byMonth: Map[Int, Long] = Map(12 -> 101409900, 6 -> 83971000, 2 -> 64493900, 1 -> 69254700, 10 -> 75205100, 7 -> 71796600, 9 -> 72730300, 3 -> 70830800, 8 -> 72794500, 11 -> 71574900, 5 -> 83564400, 4 -> 74602800)
  val basket: Double = 18426.63313537753
  val clients: Int = 2999
  val topProducts: Vector[(String, Long)] = Vector(("Riz 25 kg", 192720000), ("Téléphone A10", 92105000), ("Huile 5 L", 74269000), ("Pagne wax", 59512500), ("Téléphone X5", 59040000))
  val queryRegion: String = " SAINT louis "
  val queryFrom: String = "2026-03-01"
  val queryTo: String = "2026-03-15"
  val queryCount: Int = 134
  val querySum: Long = 2198700
  val queryFirstId: String = "T0012940"
  val days: Int = 365
  val streak: Int = 5
  val spread: (Long, Long, Long) = (49506, 912228900, 49219474750000L)
  val stdDev: Double = 25586.549277758786
  val exchangedCombined4: Int = 24
  val pairCount: Int = 225
  val topPairs: Vector[((String, String), Int)] = Vector((("Huile 5 L", "Riz 25 kg"), 59), (("Huile 5 L", "Sucre 1 kg"), 54), (("Riz 25 kg", "Sucre 1 kg"), 51), (("Riz 25 kg", "Savon x6"), 50), (("Café Touba 500 g", "Riz 25 kg"), 48))
}
