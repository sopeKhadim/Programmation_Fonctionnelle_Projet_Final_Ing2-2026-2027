// FOURNI — ne pas modifier. Le MapReduce du TP6 (sa correction), écrit avec des fonctions pures.
// Chaque partition pourrait être sur une machine différente : aucune fonction ne partage d'état.

object MapReduce {
  /** FOURNI : le numéro du réducteur qui reçoit une clé (de 0 à nReducers - 1). */
  def reducerOf[K](key: K, nReducers: Int): Int = Math.floorMod(key.hashCode, nReducers)

  // A1.a Phase map : dans chaque partition, chaque élément donne des paires
  def mapPhase[A, K, V](partitions: Vector[Vector[A]])
                       (mapper: A => Seq[(K, V)]): Vector[Vector[(K, V)]] =
    partitions.map(p => p.flatMap(mapper))

  // A1.b Agrégation locale : dans une partition, une seule paire par clé
  def combineLocally[K, V](pairs: Vector[(K, V)])(reducer: (V, V) => V): Vector[(K, V)] =
    pairs.groupMapReduce(p => p._1)(p => p._2)(reducer).toVector

  // A1.c Regroupement : le seau r reçoit, de toutes les partitions,
  //      les paires dont reducerOf(clé, nReducers) == r
  def shuffle[K, V](partitions: Vector[Vector[(K, V)]], nReducers: Int)
      : Vector[Vector[(K, V)]] =
    Vector.tabulate(nReducers) { r =>
      partitions.flatMap(p => p.filter { case (k, _) => reducerOf(k, nReducers) == r })
    }

  // A1.d Phase reduce : chaque seau réduit ses paires par clé (clés disjointes)
  def reducePhase[K, V](buckets: Vector[Vector[(K, V)]])
                       (reducer: (V, V) => V): Map[K, V] =
    buckets.map(b => b.groupMapReduce(p => p._1)(p => p._2)(reducer))
      .foldLeft(Map.empty[K, V])((acc, m) => acc ++ m)

  // A1.e Les quatre phases, avec ou sans agrégation locale
  def mapReduce[A, K, V](partitions: Vector[Vector[A]], nReducers: Int,
                         localCombine: Boolean = true)
                        (mapper: A => Seq[(K, V)])(reducer: (V, V) => V): Map[K, V] = {
    val mapped = mapPhase(partitions)(mapper)
    val sent = if (localCombine) mapped.map(p => combineLocally(p)(reducer)) else mapped
    reducePhase(shuffle(sent, nReducers))(reducer)
  }

  // A1.f Le nombre de paires envoyées au regroupement
  def exchangedPairs[A, K, V](partitions: Vector[Vector[A]], localCombine: Boolean)
                             (mapper: A => Seq[(K, V)])(reducer: (V, V) => V): Int = {
    val mapped = mapPhase(partitions)(mapper)
    val sent = if (localCombine) mapped.map(p => combineLocally(p)(reducer)) else mapped
    sent.map(p => p.size).sum
  }
}
