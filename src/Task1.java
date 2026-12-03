import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите год (введите 0 для завершения): ");
            int year = scanner.nextInt();

            if (year == 0) {
                System.out.println("Программа завершена.");
                break;
            }

            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " — високосный год");
            } else {
                System.out.println(year + " — не високосный год");
            }
        }

        scanner.close();
    }
}