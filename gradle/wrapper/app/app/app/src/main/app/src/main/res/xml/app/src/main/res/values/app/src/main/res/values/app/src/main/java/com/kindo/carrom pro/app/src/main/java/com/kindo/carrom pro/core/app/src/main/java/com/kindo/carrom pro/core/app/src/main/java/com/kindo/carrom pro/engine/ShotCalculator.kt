package com.kindo.carrompro.engine

data class Shot(
    val startX: Float,
    val startY: Float,
    val endX: Float,
    val endY: Float,
    val durationMs: Long
)

object ShotCalculator {
    /**
     * Calculates the swipe gesture required to hit the target.
     * @param strikerX Striker current X
     * @param strikerY Striker current Y
     * @param targetX Target coin X
     * @param targetY Target coin Y
     * @param mode Bot mode (Fast, Natural, Human)
     */
    fun calculateShot(strikerX: Float, strikerY: Float, targetX: Float, targetY: Float, mode: String): Shot {
        val dx = targetX - strikerX
        val dy = targetY - strikerY
        val distance = Math.hypot(dx.toDouble(), dy.toDouble()).toFloat()
        
        // Base power: Longer distance = higher power (shorter duration for faster swipe)
        var duration = (2000 / (distance / 100f)).toLong()
        
        // Mode adjustments
        when (mode) {
            "FAST" -> duration = (duration * 0.5).toLong() // Faster execution
            "HUMAN" -> duration = (duration * 1.5).toLong() // Slower, more realistic
            else -> {} // NATURAL
        }

        // Add slight randomness for Human mode to avoid detection
        val jitter = if (mode == "HUMAN") (Math.random() * 20 - 10).toFloat() else 0f

        return Shot(
            startX = strikerX,
            startY = strikerY,
            endX = targetX + jitter,
            endY = targetY + jitter,
            durationMs = duration
        )
    }
}
