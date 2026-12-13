package com.spinpick.roulette

import com.spinpick.roulette.model.WheelOption
import com.spinpick.roulette.physics.RoulettePhysicsEngine
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PhysicsEngineTest {
    @Test
    fun spinSettlesOnValidOption() {
        val engine = RoulettePhysicsEngine()
        val options = listOf(
            WheelOption(label = "A", weight = 1),
            WheelOption(label = "B", weight = 2),
            WheelOption(label = "C", weight = 1)
        )
        var settledOption: WheelOption? = null
        var ticks = 0

        engine.launchSpin(15.0)
        assertTrue(engine.isSpinning)

        for (i in 0 until 1200) {
            engine.step(
                dtSeconds = 0.016,
                activeOptions = options,
                onPinTick = { ticks++ },
                onSpinSettled = { settledOption = it }
            )
            if (!engine.isSpinning) break
        }

        assertFalse(engine.isSpinning)
        assertTrue(ticks > 0)
        assertTrue(settledOption != null && options.any { it.id == settledOption!!.id })
    }
}
