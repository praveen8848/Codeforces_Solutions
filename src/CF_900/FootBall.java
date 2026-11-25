
import java.util.Scanner;

public class FootBall {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNext()) {
            String situation = scanner.next();

            if (situation.contains("0000000") || situation.contains("1111111")) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        scanner.close();
    }
}
