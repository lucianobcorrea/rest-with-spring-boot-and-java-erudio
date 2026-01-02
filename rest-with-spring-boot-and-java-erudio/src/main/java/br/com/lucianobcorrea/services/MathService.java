package br.com.lucianobcorrea.services;

import br.com.lucianobcorrea.exception.UnsupportMathOperationException;
import br.com.lucianobcorrea.utils.NumberUtils;
import org.springframework.stereotype.Service;

import static br.com.lucianobcorrea.utils.NumberUtils.isNumeric;

@Service
public class MathService {
    public Double sum(String num1, String num2) {
        if(isNumeric(num1) && isNumeric(num2)) {
            var a = NumberUtils.convertToDouble(num1);
            var b = NumberUtils.convertToDouble(num2);
            return a + b;
        }else {
            throw new UnsupportMathOperationException("Invalid number!");
        }
    }

    public Double subtraction(String num1, String num2) {
        if(isNumeric(num1) && isNumeric(num2)) {
            var a = NumberUtils.convertToDouble(num1);
            var b = NumberUtils.convertToDouble(num2);
            return a - b;
        }else {
            throw new UnsupportMathOperationException("Invalid number!");
        }
    }

    public Double multiplication(String num1, String num2) {
        if(isNumeric(num1) && isNumeric(num2)) {
            var a = NumberUtils.convertToDouble(num1);
            var b = NumberUtils.convertToDouble(num2);
            return a * b;
        }else {
            throw new UnsupportMathOperationException("Invalid number!");
        }
    }

    public Double division(String num1, String num2) {
        if(isNumeric(num1) && isNumeric(num2)) {
            var a = NumberUtils.convertToDouble(num1);
            var b = NumberUtils.convertToDouble(num2);

            if (b == 0) {
                throw new UnsupportMathOperationException("Can't divide by zero");
            }

            return a / b;
        }else {
            throw new UnsupportMathOperationException("Invalid number!");
        }
    }

    public Double average(String num1, String num2) {
        if(isNumeric(num1) && isNumeric(num2)) {
            var a = NumberUtils.convertToDouble(num1);
            var b = NumberUtils.convertToDouble(num2);
            return (a + b) / 2;
        }else {
            throw new UnsupportMathOperationException("Invalid number!");
        }
    }

    public String squareRoot(String num1, String num2) {
        if(isNumeric(num1) && isNumeric(num2)) {
            var a = NumberUtils.convertToDouble(num1);
            var b = NumberUtils.convertToDouble(num2);
            return String.format(
                    "Square root 1 = %.2f, Square root 2 = %.2f",
                    Math.sqrt(a), Math.sqrt(b)
            );
        }else {
            throw new UnsupportMathOperationException("Invalid number!");
        }
    }
}
