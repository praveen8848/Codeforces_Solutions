

import java.util.Scanner;

public class String_Task {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.next();
        scanner.close();

        input = input.toLowerCase();

        StringBuilder result = new StringBuilder();
        String vowels = "aoyeui";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (vowels.indexOf(ch) == -1) {
                result.append('.').append(ch);
            }
        }

        System.out.println(result.toString());
    }
}
