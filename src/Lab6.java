import java.util.Scanner;

public class Lab6 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("n değeri giriniz ");
        int n = sc.nextInt();
     int[] array = new int[n];

     if (n>0){
         array[0]=1;
         for (int i = 1;i<n;i++){
             array[i]=array[i-1]*2 ;
         }
     }
        for (int i = 0; i< array.length;i++){
            System.out.println(array[i]);
        }
    }
}