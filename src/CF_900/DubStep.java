

import java.util.Scanner;

public class DubStep {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String remix = scanner.next();
            String original = remix.replaceAll("(WUB)+", " ").trim();
            System.out.println(original);
        }
        scanner.close();
    }
}
