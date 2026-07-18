import java.util.Scanner;

public class Takinginputs {
    public static void main(String[] args) {
       System.out.println("Taking Input From The User");
       Scanner sc = new Scanner(System.in);
     //   System.out.println("Enter Number 1");
     //   float a = sc.nextFloat();
     //   System.out.println("Enter Number 2");
      //  float b = sc.nextFloat();
      //  float sum = a + b;
      //  System.out.print("The Sum of These Numbers is: ");
       // System.out.println(sum);
       // boolean b1 = sc.hasNextfloat();
       // System.out.println(b1);
       String str = sc.nextLine();
       System.out.println(str);
       sc.close();
    }
}