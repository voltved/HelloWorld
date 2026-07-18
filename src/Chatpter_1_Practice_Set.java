import java.util.Scanner;

public class Chatpter_1_Practice_Set {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Addition Of Three Numbers");
        System.out.println("Enter Number 1: ");
        int a = sc.nextInt();
        System.out.println("Enter Number 2: ");
        int b = sc.nextInt();
        System.out.println("Enter Number 3: ");
        int c = sc.nextInt();
        int sum = a + b + c;
        System.out.println("The Sum Of Three Numbers Is: " + sum);
        sc.close();


    }
}