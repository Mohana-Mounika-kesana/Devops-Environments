package com.example.calculator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "*")
public class CalculatorController {

    private final Calculator calculator;

    public CalculatorController(Calculator calculator) {
        this.calculator = calculator;
    }

    @PostMapping("/calculate")
    public CalculationResponse calculate(@RequestBody CalculationRequest request) {
        if (request.operand1() == null || request.operator() == null || request.operator().isBlank()
                || request.operand2() == null) {
            throw new IllegalArgumentException("operand1, operator and operand2 are required");
        }

        double result = calculator.calculate(request.operand1(), request.operator(), request.operand2());
        return new CalculationResponse(result);
    }

    @ExceptionHandler({IllegalArgumentException.class, ArithmeticException.class})
    public ResponseEntity<ApiError> handleCalculationError(RuntimeException exception) {
        return ResponseEntity.badRequest().body(new ApiError(exception.getMessage()));
    }

    public record CalculationRequest(Double operand1, String operator, Double operand2) {
    }

    public record CalculationResponse(double result) {
    }

    public record ApiError(String message) {
    }
}
