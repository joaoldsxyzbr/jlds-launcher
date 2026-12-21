package br.joaoldsxyz.jldslauncher.core

object AppOrdering {
    fun sortKey(label: String, id: String): String {
        return SearchNormalizer.normalize(label) + "\u0000" + id
    }
}
