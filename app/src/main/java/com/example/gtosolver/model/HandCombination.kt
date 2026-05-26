package com.example.gtosolver.model

data class HandCombination(
    val rank1: Rank,
    val rank2: Rank,
    val isSuited: Boolean
) {
    val label: String
        get() {
            val r1 = rank1.symbol
            val r2 = rank2.symbol
            return if (rank1 == rank2) {
                "$r1$r2"
            } else if (isSuited) {
                "$r1${r2}s"
            } else {
                "$r1${r2}o"
            }
        }
}
