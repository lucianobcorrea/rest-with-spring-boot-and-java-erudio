package br.com.lucianobcorrea.controllers;

import br.com.lucianobcorrea.exception.UnsupportMathOperationException;
import br.com.lucianobcorrea.services.MathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    @Autowired
    MathService mathService;

    @RequestMapping("/sum/{num1}/{num2}")
    public Double sum(@PathVariable String num1, @PathVariable String num2) throws UnsupportMathOperationException {
        return mathService.sum(num1, num2);
    }

    @RequestMapping("/subtraction/{num1}/{num2}")
    public Double subtraction(@PathVariable String num1, @PathVariable String num2) throws UnsupportMathOperationException {
        return mathService.subtraction(num1, num2);
    }

    @RequestMapping("/division/{num1}/{num2}")
    public Double division(@PathVariable String num1, @PathVariable String num2) throws UnsupportMathOperationException {
        return mathService.division(num1, num2);
    }

    @RequestMapping("/multiplication/{num1}/{num2}")
    public Double multiplication(@PathVariable String num1, @PathVariable String num2) throws UnsupportMathOperationException {
        return mathService.multiplication(num1, num2);
    }

    @RequestMapping("/average/{num1}/{num2}")
    public Double average(@PathVariable String num1, @PathVariable String num2) throws UnsupportMathOperationException {
        return mathService.average(num1, num2);
    }

    @RequestMapping("/square-root/{num1}/{num2}")
    public String squareRoot(@PathVariable String num1, @PathVariable String num2) throws UnsupportMathOperationException {
        return mathService.squareRoot(num1, num2);
    }
}
