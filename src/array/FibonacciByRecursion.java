package array;

public class FibonacciByRecursion {

    static int fib(int n) {
        if(n != 1 && n != 0) {
            return fib(n - 1) + fib(n - 2);
        }
        else {
            if (n == 1) {
                return 1;
            }else {
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        int result = fib(4);
        System.out.println(result);
    }
}
