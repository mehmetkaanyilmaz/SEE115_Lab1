import java.util.Scanner;

public class Lab5Bonus  {
    public static int fib(int a){
        if (a == 1) {
            return 1;
        }
        if (a <= 0) {
            return 0;
        }
        return fib(a - 1) + fib(a - 2);
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        System.out.println(fib(input));
    }
}
