package br.joaoldsxyz.jldslauncher.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FolderLogicTest {

    @Test
    fun deve_criar_pasta_ao_soltar_app_sobre_outro_app() {
        assertTrue(
            FolderLogic.shouldCreateFolder(
                draggedId = "app-1",
                targetId = "app-2",
                draggedType = HomeItemType.APP,
                targetType = HomeItemType.APP
            )
        )
    }

    @Test
    fun nao_deve_criar_pasta_com_o_mesmo_item() {
        assertFalse(
            FolderLogic.shouldCreateFolder(
                "app-1",
                "app-1",
                HomeItemType.APP,
                HomeItemType.APP
            )
        )
    }

    @Test
    fun nao_deve_criar_pasta_a_partir_de_uma_pasta() {
        assertFalse(
            FolderLogic.shouldCreateFolder(
                "folder-1",
                "app-1",
                HomeItemType.FOLDER,
                HomeItemType.APP
            )
        )
    }

    @Test
    fun deve_respeitar_limite_de_cinco_itens_no_dock() {
        assertTrue(FolderLogic.canPlaceInDock(4, movingWithinDock = false))
        assertFalse(FolderLogic.canPlaceInDock(5, movingWithinDock = false))
        assertTrue(FolderLogic.canPlaceInDock(5, movingWithinDock = true))
    }

    @Test
    fun deve_calcular_a_proxima_posicao() {
        assertEquals(0, FolderLogic.nextPosition(emptyList()))
        assertEquals(3, FolderLogic.nextPosition(listOf(0, 2, 1)))
        assertEquals(3, FolderLogic.nextPosition(listOf(-1, 2)))
    }

    @Test
    fun deve_encontrar_o_alvo_que_contem_o_ponto() {
        val targets = listOf(
            DropTarget("app-1", HomeItemType.APP, 0f, 0f, 100f, 100f)
        )

        assertEquals("app-1", FolderLogic.findDropTarget(50f, 50f, targets))
        assertNull(FolderLogic.findDropTarget(150f, 150f, targets))
    }
}
