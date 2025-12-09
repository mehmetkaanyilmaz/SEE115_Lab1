import java.util.Scanner;
public class Lab5Assignment1 {
    public static int sumDigits (int a){
        int b = 0;
        if (a<0){
            b = a * -1;
        }
        else {
            b = a;
        }

        float b1 = b;
        if ((b1 / 10) < 1){
            return b;
        }
        return (b % 10) + sumDigits(b/10);
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        System.out.println(sumDigits(input));
    }
}
