// Étape 1 — charger. (Les tests de Cleaning sont dans Etape2.test.scala.)
import CsvError._

class LoadingSuite extends munit.FunSuite {
  import Loading._
  val ok = "T0000001,2026-01-03,Dakar,C0012,Riz 25 kg,Alimentation,2,15000,especes"

  test("1.a conversions : valeurs valides") {
    assertEquals(parseDate("2026-01-03"), Right(Datasets.date("2026-01-03")))
    assertEquals(parseRegion("  SAINT louis "), Right("Saint-Louis"))
    assertEquals(parseQuantity("3"), Right(3))
    assertEquals(parsePrice("0"), Right(0L))
    assertEquals(parsePayment("mobile_money"), Right(Payment.MobileMoney))
  }

  test("1.a conversions : valeurs piégées, aucune exception") {
    assertEquals(parseDate("2026-02-30"), Left(InvalidDate("2026-02-30")))
    assertEquals(parseRegion("Gambie"), Left(UnknownRegion("Gambie")))
    assertEquals(parseQuantity("0"), Left(InvalidQuantity("0")))
    assertEquals(parseQuantity("deux"), Left(InvalidQuantity("deux")))
    assertEquals(parsePrice("-1500"), Left(InvalidPrice("-1500")))
    assertEquals(parsePrice("15 000"), Left(InvalidPrice("15 000")))
    assertEquals(parsePayment("cheque"), Left(UnknownPayment("cheque")))
  }

  test("1.b parseLine : une ligne valide, et le montant") {
    val t = parseLine(ok)
    assertEquals(t.map(_.amount), Right(30000L))
    assertEquals(t.map(x => (x.id, x.region, x.client, x.product, x.category, x.payment)),
      Right(("T0000001", "Dakar", "C0012", "Riz 25 kg", "Alimentation", Payment.Cash: Payment)))
  }

  test("1.b parseLine : la première erreur, dans l'ordre des champs") {
    assertEquals(parseLine("T1,2026-01-03,Dakar"), Left(WrongFieldCount(3)))
    assertEquals(parseLine(""), Left(WrongFieldCount(1)))
    assertEquals(parseLine(ok + ",promo"), Left(WrongFieldCount(10)))
    assertEquals(parseLine("T1,2026-02-30,Dakar,C1,Seau,Maison,1,-1500,especes"), Left(InvalidDate("2026-02-30")))
    assertEquals(parseLine("T1,2026-01-03,Dakar,C1,Seau,Maison,1,1500,"), Left(UnknownPayment("")))
  }

  test("1.c validateAll : toutes les erreurs de la ligne") {
    assertEquals(validateAll("T0000011,2026-01-08,Thiès,C0019,Lessive 3 kg,Hygiène,0,4500,cheque"),
      Left(List(InvalidQuantity("0"), UnknownPayment("cheque"))))
    assertEquals(validateAll("T1,2026-13-05,Gambie,C1,Seau,Maison,deux,15 000,"),
      Left(List(InvalidDate("2026-13-05"), UnknownRegion("Gambie"), InvalidQuantity("deux"), InvalidPrice("15 000"), UnknownPayment(""))))
    assertEquals(validateAll("T1,2026"), Left(List(WrongFieldCount(2))))
    assertEquals(validateAll(ok), parseLine(ok).left.map(e => List(e)))
  }

  test("1.d causeName : un nom par cause") {
    assertEquals(List(WrongFieldCount(3), InvalidDate(""), UnknownRegion(""), InvalidQuantity(""), InvalidPrice(""),
      UnknownPayment("")).map(causeName), List("champs", "date", "région", "quantité", "prix", "paiement"))
  }
}

abstract class LoadingChecks(name: String, ds: => Dataset) extends munit.FunSuite {
  import Loading._
  test(s"1.d load ($name) : ventes valides et rejets ; l'en-tête est ignoré") {
    assertEquals(ds.lines.size - 1, ds.expected.dataLines)
    assertEquals((ds.sales.size, ds.rejects.size), (ds.expected.valid, ds.expected.rejects))
    assert(ds.sales.forall(t => Regions.official.contains(t.region)), "les régions doivent être nettoyées")
  }

  test(s"1.d rejectsByCause ($name)") {
    assertEquals(rejectsByCause(ds.rejects), ds.expected.rejectsByCause)
  }

  test(s"1.c validateAll ($name) : d'accord avec parseLine ; lignes à plusieurs erreurs") {
    val all = ds.lines.drop(1).map(l => (parseLine(l), validateAll(l)))
    assert(all.forall { case (first, every) => first.left.toOption == every.left.toOption.map(_.head) && first.toOption == every.toOption })
    assertEquals(all.count { case (_, every) => every.left.exists(_.size >= 2) }, ds.expected.multiErrorLines)
  }
}

class LoadingMiniSuite extends LoadingChecks("petit fichier", Datasets.mini)
class LoadingBigSuite extends LoadingChecks("50 000 lignes", Datasets.big)
