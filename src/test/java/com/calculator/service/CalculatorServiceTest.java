package com.calculator.service;

import com.calculator.dto.CalculatorRequest;
import com.calculator.dto.CalculatorResponse;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    private CalculatorRequest req(double a, double b, String op) {
        CalculatorRequest r = new CalculatorRequest();
        r.setNum1(a); r.setNum2(b); r.setOperator(op);
        return r;
    }

    @Test void testAdd()      { assertEquals(7,  service.calculate(req(3, 4, "+")).getResult()); }
    @Test void testSubtract() { assertEquals(1,  service.calculate(req(5, 4, "-")).getResult()); }
    @Test void testMultiply() { assertEquals(12, service.calculate(req(3, 4, "*")).getResult()); }
    @Test void testDivide()   { assertEquals(2.5,service.calculate(req(5, 2, "/")).getResult()); }
    @Test void testPower()    { assertEquals(8,  service.calculate(req(2, 3, "pow")).getResult()); }
    @Test void testSqrt()     { assertEquals(3,  service.calculate(req(9, 0, "sqrt")).getResult()); }

    @Test
    void testDivisionByZero() {
        CalculatorResponse res = service.calculate(req(5, 0, "/"));
        assertNotNull(res.getError());
        assertTrue(res.getError().contains("zero"));
    }
}
