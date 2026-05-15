package xyz.luan.bpc.parser

import xyz.luan.bpc.Centre
import xyz.luan.bpc.Circle
import xyz.luan.bpc.Problem
import xyz.luan.bpc.Step
import xyz.luan.bpc.operation.CentreOperation.DIAMOND
import xyz.luan.bpc.operation.CentreOperation.SQUARE
import xyz.luan.bpc.operation.MarkingOperation.CROSS
import xyz.luan.bpc.operation.MarkingOperation.DOTS
import xyz.luan.bpc.operation.StepOperation.DIVIDE
import xyz.luan.bpc.operation.StepOperation.MINUS
import xyz.luan.bpc.operation.StepOperation.MULTIPLY
import xyz.luan.bpc.operation.StepOperation.PLUS
import kotlin.test.Test
import kotlin.test.assertEquals

class ParserTest {
    @Test
    fun `parses simple boards`() {
        assertEquals(
            Parser.parse(listOf()),
            Problem(circles = listOf(), centre = null, markings = mapOf()),
        )
        assertEquals(
            Parser.parse(listOf("1")),
            Problem(
                circles = listOf(Circle(steps = listOf(Step(PLUS, value = 1.0)))),
                centre = null,
                markings = mapOf(),
            ),
        )
        assertEquals(
            Parser.parse(listOf("1", "*2", "-3 /4")),
            Problem(
                circles = listOf(
                    Circle(steps = listOf(Step(PLUS, value = 1.0))),
                    Circle(steps = listOf(Step(MULTIPLY, value = 2.0))),
                    Circle(
                        steps = listOf(
                            Step(MINUS, value = 3.0),
                            Step(DIVIDE, value = 4.0),
                        ),
                    ),
                ),
                centre = null,
                markings = mapOf(),
            ),
        )
        assertEquals(
            Parser.parse(
                circles = listOf("1/2", "*5/2"),
                markings = "1/4:dots",
            ),
            Problem(
                circles = listOf(
                    Circle(steps = listOf(Step(PLUS, value = 0.5))),
                    Circle(steps = listOf(Step(MULTIPLY, value = 2.5))),
                ),
                centre = null,
                markings = mapOf(0.25 to DOTS),
            ),
        )
    }

    @Test
    fun `parses with centre and markings`() {
        assertEquals(
            Parser.parse(
                circles = listOf("+1", "-2", "*3", "/4"),
                centre = "- square diamond",
                markings = "1:dots 4:cross",
            ),
            Problem(
                circles = listOf(
                    Circle(steps = listOf(Step(PLUS, value = 1.0))),
                    Circle(steps = listOf(Step(MINUS, value = 2.0))),
                    Circle(steps = listOf(Step(MULTIPLY, value = 3.0))),
                    Circle(steps = listOf(Step(DIVIDE, value = 4.0))),
                ),
                centre = Centre(
                    applyTo = MINUS,
                    operations = listOf(SQUARE, DIAMOND),
                ),
                markings = mapOf(1.0 to DOTS, 4.0 to CROSS),
            ),
        )
    }
}
