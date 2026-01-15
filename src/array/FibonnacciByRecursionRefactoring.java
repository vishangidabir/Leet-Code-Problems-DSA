package array;

public class FibonnacciByRecursionRefactoring {
    static int fibonnacci(int n) {
        if (n == 0){
            return 0;
        }else if (n == 1){
            return 1;
        }
        else {
            return fibonnacci(n-1) + fibonnacci(n-2);
        }
    }

    public static void main(String[] args) {
        int result = fibonnacci(4);
        System.out.println(result);
    }
}
