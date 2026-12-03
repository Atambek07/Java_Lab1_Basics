import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите два натуральных числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int gcdResult = gcd(a, b);
        int lcmResult = a / gcdResult * b;

        System.out.println("НОД: " + gcdResult);
        System.out.println("НОК: " + lcmResult);

        scanner.close();
    }

    static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}