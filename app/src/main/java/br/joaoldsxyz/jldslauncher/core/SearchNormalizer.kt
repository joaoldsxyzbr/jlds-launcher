package br.joaoldsxyz.jldslauncher.core

import java.text.Normalizer
import java.util.Locale

object SearchNormalizer {
    private val combiningMarks = Regex("\\p{M}+")
    private val whitespace = Regex("\\s+")

    fun normalize(value: String): String {
        return Normalizer.normalize(value, Normalizer.Form.NFD)
            .replace(combiningMarks, "")
            .lowercase(Locale.ROOT)
            .trim()
            .replace(whitespace, " ")
    }

    fun matches(query: String, label: String): Boolean {
        return normalize(label).contains(normalize(query))
    }
}
