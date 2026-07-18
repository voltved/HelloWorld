
public class Chapter_2_Operators {
    public static void main(String[] args) {
        int a = 6 * 5 - 34 / 2;
        /*
           Here highest precidency goes to * and /. They are evulated 
           on the basis of their associativity which is left to right.
           a = 30 - 34 / 2
              a = 30 - 17     Here the value of a is 13 because the division operator has higher precedence than the subtraction operator.
              a = 13
        */
        int b = 60 / 5 - 34 * 2;
        /*
           b = 12 - 34 * 2
              b = 12 - 68     Here the value of b is -56 because the multiplication operator has higher precedence than the subtraction operator.
              b = -56
        */
        System.out.println(b);
        System.out.println(a);
        // Precedence and Associativity

    }
}