package br.joaoldsxyz.jldslauncher.core

import kotlin.math.abs

enum class Gesture {
    NONE,
    OPEN_DRAWER,
    OPEN_SEARCH
}

object GestureClassifier {
    private const val LONG_SWIPE_FACTOR = 2f
    private const val FLING_VELOCITY = 500f

    fun classify(
        dx: Float,
        dy: Float,
        velocityX: Float,
        velocityY: Float,
        touchSlop: Float
    ): Gesture {
        val distanceX = abs(dx)
        val distanceY = abs(dy)
        if (distanceY <= distanceX) return Gesture.NONE

        val longSwipe = distanceY >= touchSlop * LONG_SWIPE_FACTOR
        val fling = distanceY > touchSlop &&
            abs(velocityY) >= FLING_VELOCITY &&
            abs(velocityY) > abs(velocityX)
        if (!longSwipe && !fling) return Gesture.NONE

        return if (dy < 0f) Gesture.OPEN_DRAWER else Gesture.OPEN_SEARCH
    }
}
