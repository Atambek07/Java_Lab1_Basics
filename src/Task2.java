import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Сколько чисел вывести(0 - завершение программы): ");
            int num = scanner.nextInt();

            if (num == 0){
                System.out.println("Программа завершена.");
                break;
            }
            long a = 1;
            long b = 1;

            for (int i = 1; i <= num; i++) {
                System.out.print(a + " ");

                long next = a + b;
                a = b;
                b = next;
            }
            System.out.println();
        }

        scanner.close();
    }
}