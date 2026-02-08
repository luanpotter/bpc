package xyz.luan.bpc.calculator

import xyz.luan.bpc.Circle
import xyz.luan.bpc.Problem
import xyz.luan.bpc.Step
import xyz.luan.bpc.operation.StepOperation.DIVIDE
import xyz.luan.bpc.operation.StepOperation.MINUS
import xyz.luan.bpc.operation.StepOperation.MULTIPLY
import xyz.luan.bpc.operation.StepOperation.PLUS
import kotlin.test.Test
import kotlin.test.assertEquals

class CalculatorTest {
    @Test
    fun `calculates simple problems`() {
        test(Problem(circles = listOf()), 0.0)
        test(
            problem = Problem(circles = listOf(Circle(steps = listOf(Step(PLUS, value = 1.0))))),
            result = 1.0,
        )
        test(
            problem = Problem(
                circles = listOf(
                    Circle(steps = listOf(Step(PLUS, value = 10.0))),
                    Circle(steps = listOf(Step(MULTIPLY, value = 2.0))),
                    Circle(steps = listOf(Step(MINUS, value = 4.0))),
                    Circle(steps = listOf(Step(DIVIDE, value = 8.0))),
                ),
            ),
            result = 2.0,
        )
    }

    private fun test(problem: Problem, result: Double) {
        assertEquals(Calculator.process(problem), result)
    }
}
