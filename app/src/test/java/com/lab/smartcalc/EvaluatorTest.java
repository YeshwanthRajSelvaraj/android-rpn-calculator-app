package com.lab.smartcalc;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class EvaluatorTest {
    private final SmartCalcEvaluator evaluator = new SmartCalcEvaluator();

    @Test public void precedence() throws Exception {
        assertEquals(14, evaluator.evaluate("2+3*4"), 1e-9);
        assertEquals(20, evaluator.evaluate("(2+3)*4"), 1e-9);
        assertEquals(512, evaluator.evaluate("2^3^2"), 1e-9);
    }

    @Test public void angleUnits() throws Exception {
        assertEquals(0.5, evaluator.evaluate("sin(30)"), 1e-9);
        evaluator.setDegreesMode(false);
        assertEquals(1, evaluator.evaluate("sin(π/2)"), 1e-9);
    }

    @Test public void invalidExpressions() {
        assertThrows(Exception.class, () -> evaluator.evaluate("1/0"));
        assertThrows(Exception.class, () -> evaluator.evaluate("(2+"));
    }
}
