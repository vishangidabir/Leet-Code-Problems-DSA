package array;

public class SumOfAllNumbers {
    static int sum(int n){
    int sum = 0;
    for(int i =0; i<=n;i++){
        sum +=i;
    }
    return sum;
    }


    public static void main(String[] args) {
        int result = sum(10);
        System.out.println("The sum of all number upto 10 = " + result);
    }
}
