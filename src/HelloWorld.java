import java.util.Scanner;
public class HelloWorld {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
           System.out.println("Enter your name:");
           String a = sc.nextLine();
           System.out.println("Enter your age:");
            int b = sc.nextInt();
            System.out.printf("Your age is %02d",b);
            System.out.println();
                b++;
                System.out.printf("Hello " + a + " next year your age will be %02d",b );
                    System.out.println();


        System.out.println("Enter a float");
        float c = sc.nextFloat();
        int cInt = (int) c;
        System.out.print(cInt);
        System.out.println();


        System.out.println("Enter an amount in kuruş");
        int kurus =sc.nextInt();
        float tl =  kurus/ 100f;
        int remainkurus=kurus%3;
        int lira=(int) tl;


        System.out.println("Amount in Tl "+ tl);
        System.out.println("Amount Tl per person "+ tl/3);
        System.out.println("Amount Tl per person "+ lira/3);
        System.out.println("remaining kurus "+ remainkurus);


        int x = 5;
        System.out.println(x++); // post-increment
        System.out.println(++x); // pre-increment
        x = 3;
        int y = x++ + ++x + x--;
        System.out.println("x = " + x + ", y = " + y);


        System.out.print("1.quiz sonucu: ");
        float q1 = sc.nextFloat();

        System.out.print("2.quiz sonucu: ");
        float q2 = sc.nextFloat();

        System.out.print("3.quiz sonucu: ");
        float q3 = sc.nextFloat();


        System.out.print("final sonucu: ");
        float finalsonucu = sc.nextInt();

        float quizortalamasi = (q1 + q2 + q3) / 3;

        float finalgrade = (quizortalamasi * 4/10) + (finalsonucu *6/10);
        System.out.println("Your Final Grade is : " + finalgrade);

        System.out.println("Celcius değerini girin: ");
        int cel = sc.nextInt();
        int fah = cel*9/5 +32;
        System.out.println("Fahreneit: "+ fah);
    }
}