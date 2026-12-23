package org.polyfrost.vanillahud.test

//? if = 1.8.9 {
/*import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.polyfrost.vanillahud.render.ContainerScale

class ContainerScaleTest {

    @Test
    fun `scaleFromOption maps dropdown indices cleanly`() {
        assertEquals(ContainerScale.NO_OVERRIDE, ContainerScale.scaleFromOption(0))
        assertEquals(1, ContainerScale.scaleFromOption(1))
        assertEquals(2, ContainerScale.scaleFromOption(2))
        assertEquals(3, ContainerScale.scaleFromOption(3))
        assertEquals(4, ContainerScale.scaleFromOption(4))
        assertEquals(5, ContainerScale.scaleFromOption(5))
        assertEquals(6, ContainerScale.scaleFromOption(6))
        assertEquals(ContainerScale.AUTO_SCALE, ContainerScale.scaleFromOption(7))
        assertEquals(ContainerScale.NO_OVERRIDE, ContainerScale.scaleFromOption(-1))
        assertEquals(ContainerScale.NO_OVERRIDE, ContainerScale.scaleFromOption(99))
    }

    @Test
    fun `nested push and pop restores previous scale override`() {
        assertEquals(ContainerScale.NO_OVERRIDE, ContainerScale.getActiveScaleOverride())
        val outer = ContainerScale.pushScale(3)
        try {
            assertEquals(3, ContainerScale.getActiveScaleOverride())
            val inner = ContainerScale.pushScale(ContainerScale.NO_OVERRIDE)
            try {
                assertEquals(ContainerScale.NO_OVERRIDE, ContainerScale.getActiveScaleOverride())
            } finally {
                ContainerScale.popOverride(inner)
            }
            assertEquals(3, ContainerScale.getActiveScaleOverride())
        } finally {
            ContainerScale.popOverride(outer)
        }
        assertEquals(ContainerScale.NO_OVERRIDE, ContainerScale.getActiveScaleOverride())
    }
}
*///?}
