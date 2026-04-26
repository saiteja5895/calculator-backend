package com.calculator.dto;

public class CalculatorResponse {
    private double result;
    private String expression;
    private String error;

    public CalculatorResponse(double result, String expression) {
        this.result = result;
        this.expression = expression;
    }

    public CalculatorResponse(String error) {
        this.error = error;
    }

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }

    public String getExpression() { return expression; }
    public void setExpression(String expression) { this.expression = expression; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}
