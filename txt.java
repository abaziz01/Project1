public class Test {

    // Renamed method (addNumbers -> sum)
    public static int sum(int a, int b) {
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
        return -1;
    }

    public static void showResult(int result) {
        System.out.println("Output = " + result);
    }

    // Extracted method (new refactoring)
    public static void printIndex() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Index i = " + i);
        }
    }

    public static void main(String[] args) {

        int x = 20;
        int y = 5;

        int sumResult = sum(x, y);
        showResult(sumResult);

        int diffResult = subtract(x, y);
        showResult(diffResult);

        int mulResult = multiply(x, y);
        showResult(mulResult);

        int divResult = divide(x, y);
        showResult(divResult);

        // method call instead of loop (refactoring)
        printIndex();

        int totalSum = 0;
        for (int i = 1; i <= 20; i++) {
            totalSum = totalSum + i;
        }

        System.out.println("Final Total = " + totalSum);
    }
}