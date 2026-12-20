package io.github.maximemet.supercalc.engine

import kotlin.test.Test
import kotlin.test.assertEquals

/** Regression coverage for the calculator's A/C keyboard commands. */
class CombinatoricsTest {

    private val engine = SymjaEngine()

    @Test
    fun combinationAndArrangementCommandsProduceCalculatedResults() {
        val session = CalculationSession(engine)

        session.setFormula("(Factorial(3)/(Factorial(2)*Factorial(3-2)))", "C_{3}^{2}")
        assertEquals("3", session.evaluateCurrentAsLatex())

        session.setFormula("(Factorial(3)/Factorial(3-2))", "A_{3}^{2}")
        assertEquals("6", session.evaluateCurrentAsLatex())

        session.setFormula("(Factorial(5)/(Factorial(0)*Factorial(5-0)))", "C_{5}^{0}")
        assertEquals("1", session.evaluateCurrentAsLatex())

        session.setFormula("(Factorial(5)/Factorial(5-5))", "A_{5}^{5}")
        assertEquals("120", session.evaluateCurrentAsLatex())
    }
}
