import java.util.Scanner;

public class Lab5Assignment0 {
    public static int factorial(int a) {
            if (a == 0) {
                return 1;
            }
            return a * factorial(a-1);
        }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        System.out.println(factorial(input));
    }
}
