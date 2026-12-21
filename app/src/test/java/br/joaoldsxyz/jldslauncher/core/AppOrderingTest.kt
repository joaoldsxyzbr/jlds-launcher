package br.joaoldsxyz.jldslauncher.core

import org.junit.Assert.assertEquals
import org.junit.Test

class AppOrderingTest {

    private data class Item(val id: String, val label: String)

    @Test
    fun deve_gerar_chave_sem_acentos() {
        assertEquals(
            "camera\u0000pkg/camera",
            AppOrdering.sortKey("Câmera", "pkg/camera")
        )
    }

    @Test
    fun deve_ordenar_nomes_com_acentos() {
        val items = listOf(
            Item("2", "banana"),
            Item("3", "Câmera"),
            Item("1", "Âncora")
        )

        val sorted = items.sortedBy { AppOrdering.sortKey(it.label, it.id) }.map { it.id }

        assertEquals(listOf("1", "2", "3"), sorted)
    }

    @Test
    fun deve_usar_id_como_desempate() {
        val items = listOf(Item("b", "App"), Item("a", "App"))

        val sorted = items.sortedBy { AppOrdering.sortKey(it.label, it.id) }.map { it.id }

        assertEquals(listOf("a", "b"), sorted)
    }
}
