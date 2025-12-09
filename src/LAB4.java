import java.util.Scanner;
import java.util.SortedMap;

public class LAB4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a int number ");
        int sayi = sc.nextInt();

        for (int a  = 1; a<=sayi; a++) {
            for (int b = 1; b <= a; b++) {
                System.out.print("*");
            }
            System.out.println();
        }  //scenerio 2
        int sum=0;
        System.out.println("Enter the first number ");
        int ilksayi= sc.nextInt();
        System.out.println("Enter the second number ");
        int ikincisayi = sc.nextInt();
        for (int i =ilksayi;i<=ikincisayi;i++){
            sum+=i;
        }
        System.out.println(sum);
            //scenerio 3
        System.out.println("enter a number ");
        int m = sc.nextInt();
        int i = 1;
        int faktoryel=1;
        while (i<=m) {
            faktoryel*=i;
            i++;
        }
        System.out.println(faktoryel);
        //scenerio 4
        System.out.println("Ter çevirilecek sayıyı girin ");
        int n = sc.nextInt();
        int ters =0;
         while (n!=0){
             int basamak= n % 10;
             ters = ters*10 + basamak;
             n = n/10; }
        System.out.println("ters hali :"+ ters);
        //scenerio 5
        int b = sc.nextInt();
        int a = 0;
        int result = 0;
        for (a = 1; a<=b;a++){
            result = a;
            if (b <= 0){
                System.out.println("Please enter a valid number.");
            }
            if (result % 3 == 0  && result % 5 == 0){
                System.out.print("FizzBuzz ");
                continue;
            }
            if(result % 3 == 0 && result % 5 != 0){
                System.out.print("Fizz ");
                continue;
            }
            if(result % 3 != 0 && result % 5 == 0){
                System.out.print("Buzz ");
                continue;
            }
            System.out.print(result + " ");
        }

        System.out.println("Enter start: ");
        int n1 = sc.nextInt();
        System.out.println("Enter end: ");
        int end = sc.nextInt();
        int loop = 1001;

        boolean isPrime = true;
        for (int z = 2; z < n1; z++) {
            if (n1 % z == 0) {
                isPrime = false;
                break;
            }
        }   //scenerio 6
        for (int floop=1;floop<=loop;floop++) {
            if (n1 == end){
                break;
            }
            else if (floop == 1000){
                System.out.println("Infinite loop detected!");
            }
            else if (n1 % 2 == 0) {
                n1 = n1 / 2;
                continue;
            }
            else if (n1 % 3 == 0) {
                n1 = n1+4;
                continue;
            }

            else if (isPrime && n1 > 1){
                n1 = n1*2;
                continue;
            }
            else {
                n1= n1+1;
                continue;
            }
        }
        System.out.println("Finally, start and end is equal.");
    }
}



