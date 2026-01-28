package com.lambda_expression;

public class JavaTester {

    public static void main(String args[]) {
        JavaTester tester = new JavaTester();

        //with type declaration
        MathOperation<Integer> addition = ( a, b) -> a + b;

        //with out type declaration
        MathOperation<Integer> subtraction = (a, b) -> a - b;

        //with return statement along with curly braces
        MathOperation<Double> multiplication = ( a, b) -> { return a * b; };

        //without return statement and without curly braces
        MathOperation<Double> division = ( a, b) -> a / b;

        System.out.println("10 + 5 = " + tester.operate(10, 5, addition));
        System.out.println("10 - 5 = " + tester.operate(10, 5, subtraction));
        System.out.println("10 x 5 = " + tester.operate(10.0, 5.0, multiplication));
        System.out.println("10 / 5 = " + tester.operate(10.0, 3.0, division));

        //without parenthesis
        GreetingService greetService1 = message -> System.out.println("Hello " + message);

        //with parenthesis
        GreetingService greetService2 = (message) -> System.out.println("Hello " + message);

        greetService1.sayMessage("Mahesh");
        greetService2.sayMessage("Suresh");
    }

    interface MathOperation <E> {
         E operation(E a, E b);
    }

    interface GreetingService {
        void sayMessage(String message);
    }

    private <T> T operate(T a, T b, MathOperation<T> mathOperation) {
        return mathOperation.operation(a, b);
    }
}