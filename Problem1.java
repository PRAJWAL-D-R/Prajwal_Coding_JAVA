import java.util.Scanner;

class Calculator {
    double a, b;
    String op;

    Calculator(double a, double b, String op) {
        this.a = a;
        this.b = b;
        this.op = op;
    }

    double getResult() {
        switch (op) {
            case "add": return a + b;
            case "sub": return a - b;
            case "mul": return a * b;
            case "div": return b != 0 ? a / b : Double.NaN;
            default: return 0;
        }
    }
}

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        String op = sc.next();
        Calculator c = new Calculator(a, b, op);
        System.out.println(c.getResult());
    }
}
