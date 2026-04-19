public class Test {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        if (b != 0) {
            return a / b;
        }
        return 0;
    }

    public static void printResult(int result) {
        System.out.println("Result = " + result);
    }

    public static void main(String[] args) {

        int x = 10;
        int y = 5;

        int sum = add(x, y);
        printResult(sum);

        int diff = subtract(x, y);
        printResult(diff);

        int mul = multiply(x, y);
        printResult(mul);

        int div = divide(x, y);
        printResult(div);

        for (int i = 0; i < 5; i++) {
            System.out.println("Loop i = " + i);
        }

        int total = 0;
        for (int i = 1; i <= 10; i++) {
            total = total + i;
        }

        System.out.println("Total = " + total);
    }
}