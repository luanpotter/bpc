package xyz.luan.bpc

import kotlin.test.Test
import kotlin.test.assertEquals

class BPCTest {
    @Test
    fun `basic inputs`() {
        test("1", expected = 1.0)
        test("1", "2", expected = 3.0)
        test("1", "-2", "+4", expected = 3.0)
        test("-1 -4 -3", "/8", "", "-6", "- square", expected = 4.0)
        test("+1 +15", "*15", "*15", "+14", "", "15:cross", expected = 15.0)
    }

    private fun test(
        vararg entries: String,
        expected: Double,
    ) {
        val inputs = entries.toList()
        assertEquals(
            BPC.resolve(
                circles = inputs.safeSubList(0, 4),
                centre = inputs.safeSubList(4, 5).singleOrNull().orEmpty(),
                markings = inputs.safeSubList(5, 6).singleOrNull().orEmpty(),
            ),
            expected,
        )
    }

    private fun <T> List<T>.safeSubList(from: Int, to: Int): List<T> {
        val minIndex = from.coerceAtLeast(0).coerceAtMost(size)
        val maxIndex = to.coerceAtLeast(0).coerceAtMost(size)
        return toList().subList(minIndex, maxIndex)
    }
}
