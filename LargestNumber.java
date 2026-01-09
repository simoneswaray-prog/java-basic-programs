import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();

        System.out.print("Enter b: ");
        int b = sc.nextInt();

        System.out.print("Enter c: ");
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("The largest number is a = " + a);
        } else if (b >= a && b >= c) {
            System.out.println("The largest number is b = " + b);
        } else {
            System.out.println("The largest number is c = " + c);
        }

        sc.close();
    }
}
