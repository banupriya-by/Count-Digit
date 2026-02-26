import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int digit = scanner.nextInt();
        int count = 0;

        while (digit > 0) {
            digit /= 10;
            count++;
        }
        System.out.println(count);
    }
}