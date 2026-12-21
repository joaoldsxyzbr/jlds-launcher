package br.joaoldsxyz.jldslauncher.core

import org.junit.Assert.assertEquals
import org.junit.Test

class GestureClassifierTest {

    @Test
    fun deve_abrir_gaveta_com_deslize_para_cima() {
        val result = GestureClassifier.classify(
            dx = 0f,
            dy = -140f,
            velocityX = 0f,
            velocityY = -900f,
            touchSlop = 48f
        )

        assertEquals(Gesture.OPEN_DRAWER, result)
    }

    @Test
    fun deve_abrir_busca_com_deslize_para_baixo() {
        val result = GestureClassifier.classify(
            dx = 0f,
            dy = 140f,
            velocityX = 0f,
            velocityY = 900f,
            touchSlop = 48f
        )

        assertEquals(Gesture.OPEN_SEARCH, result)
    }

    @Test
    fun deve_ignorar_toque_curto() {
        val result = GestureClassifier.classify(0f, -60f, 0f, -100f, 48f)

        assertEquals(Gesture.NONE, result)
    }

    @Test
    fun deve_ignorar_gesto_horizontal() {
        val result = GestureClassifier.classify(200f, -140f, 900f, -900f, 48f)

        assertEquals(Gesture.NONE, result)
    }

    @Test
    fun deve_aceitar_deslize_longo_mesmo_sem_velocidade() {
        val result = GestureClassifier.classify(0f, -200f, 0f, -50f, 48f)

        assertEquals(Gesture.OPEN_DRAWER, result)
    }
}
