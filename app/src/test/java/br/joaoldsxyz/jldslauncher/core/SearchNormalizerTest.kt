package br.joaoldsxyz.jldslauncher.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchNormalizerTest {

    @Test
    fun deve_ignore_acentos_e_maiusculas() {
        assertEquals("camera", SearchNormalizer.normalize("  Câmera  "))
    }

    @Test
    fun deve_normalizar_espacos() {
        assertEquals("meu app", SearchNormalizer.normalize("  Meu   App  "))
    }

    @Test
    fun deve_aceitar_busca_vazia() {
        assertTrue(SearchNormalizer.matches("", "Qualquer app"))
    }

    @Test
    fun deve_encontrar_nome_sem_acentos() {
        assertTrue(SearchNormalizer.matches("camera", "Câmera"))
    }

    @Test
    fun deve_rejeitar_nome_diferente() {
        assertFalse(SearchNormalizer.matches("camera", "Calendário"))
    }
}
