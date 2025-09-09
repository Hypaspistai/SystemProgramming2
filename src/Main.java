import java.util.Scanner;
import java.math.BigDecimal;
public class Main {
    public static void main (String[] args) {
        System.out.println("Здравствуйте! Чтобы выполнить умножение без оператора умножения (*), выберите способ: \n1 - через сложение; \n2 - через деление; \n3 - через логарифм; \n4 - через метод multiply(); \n5 - через рекурсию. \n0 - Выход из программы.");
        while (true) {
            Scanner method = new Scanner(System.in);
            System.out.print("Введите номер способа: ");
            int z = method.nextInt();
            double x = 0;
            double y = 0;
            {
                if (z > 0 && z <= 5) {
                    System.out.print("Введите первое число: ");
                    Scanner X = new Scanner(System.in);
                    x = X.nextDouble();
                    System.out.print("Введите второе число: ");
                    Scanner Y = new Scanner(System.in);
                    y = Y.nextDouble();
                }
            }
            switch (z) {
                case 1:
                    System.out.println("Умножение через сложение:");
                    Calculator addition = new Calculator();
                    System.out.println(addition.Addition(x, y));
                    break;
                case 2:
                    System.out.println("Умножение через деление:");
                    Calculator division = new Calculator();
                    System.out.println(division.Division(x, y));
                    break;
                case 3:
                    System.out.println("Умножение через логарифм:");
                    Calculator logarithm = new Calculator();
                    System.out.println(logarithm.Logarithm(x, y));
                    break;
                case 4:
                    System.out.println("Умножение через метод multiply():");
                    Calculator multiply = new Calculator();
                    System.out.println(multiply.Multiply(x, y));
                    break;
                case 5:
                    System.out.println("Умножение через рекурсию:");
                    Calculator recursion = new Calculator();
                    System.out.println(recursion.Recursion(x, y));
                    break;
                case 0:
                    System.out.println("Выход из программы...");
                    return;
                default:
                    System.out.println("Недопустимое значение! Введите корректный номер!");
                    break;
            }
        }
    }
}
class Calculator {
    public double Addition (double x, double y) {
        double c = 0;
        for (int i = 0; i < y; i++) {
            c = c + x;
        }
        return c;
    }
    public double Division (double x, double y) {
        return x / (1 / y);
    }
    public double Logarithm (double x, double y) {
        double logX = Math.log(x);
        double logY = Math.log(y);
        return Math.exp(logX + logY);
    }
    public Integer Multiply (double x, double y) {
        BigDecimal a = new BigDecimal(x);
        BigDecimal b = new BigDecimal(y);
        BigDecimal result = a.multiply(b);
        return result.intValue();
    }
    public double Recursion (double x, double y) {
        if (y == 0) {
            return 0;
        }
        if (y < 0) {
            return -Recursion(x, -y);
        }
        return x + Recursion(x, y - 1);
    }
}