
class Calculator {
    int a, b;

    Calculator(int x, int y) {
        a = x;
        b = y;
    }

    void add() {
        System.out.println("Addition = " + (a + b));
    }

    void multiply() {
        System.out.println("Multiplication = " + (a * b));
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator(10, 5);

        c.add();
        c.multiply();
    }
}
