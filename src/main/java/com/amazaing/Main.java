package com.amazaing;

import com.amazaing.lambda.Calculator;

import java.util.List;

public class Main {
    static void main() {

//        EXPRESIONES LAMBDA

//        Clase anónima:
//        Calculator add = new Calculator() {
//            @Override
//            public int calculate(int a, int b) {
//                return a + b;
//            }
//        };

        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println(add.calculate(20, 10));
        System.out.println(subtract.calculate(20, 10));
        System.out.println(multiply.calculate(20, 10));

        showResult(20, 10, add);
        showResult(20, 10, subtract);
        showResult(20, 10, multiply);
        showResult(20, 10, (a, b) -> a / b);

        List<String> names = List.of("Ana", "Beatriz", "Carlos");
        names.forEach(name -> System.out.println(name));
    }

    public static void showResult(int a, int b, Calculator calculator) {
        int result = calculator.calculate(a, b);
        System.out.println(result);
    }
}
