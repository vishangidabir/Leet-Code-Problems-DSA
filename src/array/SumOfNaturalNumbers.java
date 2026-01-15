package array;

public class SumOfNaturalNumbers {

    static int sumOfNaturalNumbers(int n) {
        if(n!=0){
            return n + sumOfNaturalNumbers(n-1);
        }else {
            return n;
        }
    }

    public static void main(String[] args) {
        int result = sumOfNaturalNumbers(10);
        System.out.println("Sum of Natural Numbers: " +result);
    }
}
