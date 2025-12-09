import java.util.Scanner;

public class Lab5Assignment2 {
    public static long power(long base, int exp){
        if (exp == 0) {
            if (base == 0){
                return -987654321;
            }
            else {
                return 1;
            }
        }
        return base * power(base, exp - 1);
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter a Base and a Exponent.");
        long base = scanner.nextLong();
        int exp = scanner.nextInt();
        if ((power(base, exp)) == -987654321) {
            System.out.println("UNDEFINED");
        }
        else {
            System.out.println(power(base, exp));
        }

    }
}
