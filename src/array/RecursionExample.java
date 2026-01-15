package array;

public class RecursionExample {
    //factorial = n * factorial(n-1)
    //factorial 1 = 1
    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }else{
            return n * factorial(n-1);
        }
    }
    public static void main(String[] args) {
    int x = 5;
        System.out.println("The value of factorial " + x + " is = " +factorial(x));
    }
}
