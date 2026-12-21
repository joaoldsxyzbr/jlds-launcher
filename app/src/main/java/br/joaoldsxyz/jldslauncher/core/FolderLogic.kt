package br.joaoldsxyz.jldslauncher.core

enum class HomeItemType {
    APP,
    FOLDER
}

data class DropTarget(
    val id: String,
    val type: HomeItemType,
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float
)

object FolderLogic {
    private const val MAX_DOCK_ITEMS = 5

    fun shouldCreateFolder(
        draggedId: String,
        targetId: String,
        draggedType: HomeItemType,
        targetType: HomeItemType
    ): Boolean {
        return draggedId != targetId &&
            draggedType == HomeItemType.APP &&
            targetType == HomeItemType.APP
    }

    fun canPlaceInDock(currentCount: Int, movingWithinDock: Boolean): Boolean {
        return currentCount in 0..MAX_DOCK_ITEMS &&
            (movingWithinDock || currentCount < MAX_DOCK_ITEMS)
    }

    fun nextPosition(positions: List<Int>): Int {
        return positions.filter { it >= 0 }.maxOrNull()?.plus(1) ?: 0
    }

    fun findDropTarget(x: Float, y: Float, targets: List<DropTarget>): String? {
        return targets.lastOrNull { target ->
            x >= target.left && x < target.right &&
                y >= target.top && y < target.bottom
        }?.id
    }
}
