public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println(calculator.add(10, 5));
        System.out.println(calculator.subtract(10, 5));
        System.out.println(calculator.multiply(10, 5));
        System.out.println(calculator.divide(10, 5));
    }
}