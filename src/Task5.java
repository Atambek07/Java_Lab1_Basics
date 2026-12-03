import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = scanner.nextLine();

        System.out.println("Длина: " + input.length());
        System.out.println("Верхний регистр: " + input.toUpperCase());

        String lower = input.toLowerCase();
        String vowels = "аеёиоуыэюяaeiou";
        int vowelCount = 0;
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (vowels.indexOf(c) >= 0) {
                vowelCount++;
            }
        }
        System.out.println("Гласных: " + vowelCount);

        String clean = lower.replace(" ", "");
        boolean isPalindrome = true;
        int len = clean.length();
        for (int i = 0; i < len / 2; i++) {
            if (clean.charAt(i) != clean.charAt(len - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Палиндром: да");
        } else {
            System.out.println("Палиндром: нет");
        }

        scanner.close();
    }
}