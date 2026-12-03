import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int secret = (int) (Math.random() * 100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("Я загадал число от 1 до 100. Попробуйте угадать!");

        do {
            System.out.print("Ваш вариант: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < secret) {
                System.out.println("Больше!");
            } else if (guess > secret) {
                System.out.println("Меньше!");
            }
        } while (guess != secret);

        System.out.println("Угадали! Количество попыток: " + attempts);

        scanner.close();
    }
}