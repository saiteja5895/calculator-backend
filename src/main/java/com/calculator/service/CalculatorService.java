package com.calculator.service;

import com.calculator.dto.CalculatorRequest;
import com.calculator.dto.CalculatorResponse;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public CalculatorResponse calculate(CalculatorRequest request) {
        double a = request.getNum1();
        double b = request.getNum2();
        String op = request.getOperator();
        String expression = a + " " + op + " " + b;

        return switch (op) {
            case "+" -> new CalculatorResponse(a + b, expression);
            case "-" -> new CalculatorResponse(a - b, expression);
            case "*" -> new CalculatorResponse(a * b, expression);
            case "/" -> {
                if (b == 0) yield new CalculatorResponse("Division by zero is not allowed");
                yield new CalculatorResponse(a / b, expression);
            }
            case "%" -> new CalculatorResponse(a % b, expression);
            case "pow" -> new CalculatorResponse(Math.pow(a, b), expression.replace("pow", "^"));
            case "sqrt" -> {
                if (a < 0) yield new CalculatorResponse("Square root of negative number");
                yield new CalculatorResponse(Math.sqrt(a), "√" + a);
            }
            default -> new CalculatorResponse("Unknown operator: " + op);
        };
    }
}
