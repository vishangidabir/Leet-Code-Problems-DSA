package array;

public class FibonacciSeries {

    static int fibonacci(int n){
        if (n==0 || n==1){
            return n;
        }
        else {
            return fibonacci(n-1) + fibonacci(n-2);
        }
    }

    public static void main(String[] args) {
        System.out.println("The fibonacci " + 3+ " = " + fibonacci(3));
        System.out.println("The fibonacci " + 4+ " = " + fibonacci(4));
        System.out.println("The fibonacci " + 5+ " = " + fibonacci(5));

    }
}
