package patterns;
import java.util.Scanner;
public class StarPatternExample {
    public static void main(String[] args) {

        // PQ 1
//        int n=4;
//        for(int i=n;i>=0;i--){
//           for(int j=1;j<=i;j++){
//               System.out.print("*");
//           }
//           System.out.println(" ");
//           }
        // PQ 2

//        int sum = 0;
//        int n= 4;
//        int i = 0;
//        while(i<n){
//            sum += 2*i;
//            i++;
//        }
//        System.out.println("The sum is: " + sum);
//
//
//

        // PQ 3
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number : ");
//        int number = sc.nextInt();
//        int table = 1;
//        for(int i=1;i<=10;i++){
//          table = number * i;
//            System.out.println(number+"  * "+ i +" = " +table);
//        }

        // PQ 4

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number : ");
//        int number = sc.nextInt();
//        int table = 1;
//        for(int i=10;i>=1;i--){
//          table = number * i;
//            System.out.println(number+"  * "+ i +" = " +table);
//        }

        // PQ 5

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number : ");
//        int number = sc.nextInt();
//        int factorial = 1;
//        for(int i=1;i<=number;i++){
//            factorial = factorial * i;
//        }
//        System.out.println("Factorial of "+number+ " is : "+factorial);
//
//


        // PQ 6

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number : ");
//        int number = sc.nextInt();
//        int factorial = 1;
//        int i = 1;
//        while(i<=number){
//            factorial = factorial * i;
//            i++;
//        }
//        System.out.println("Factorial of "+number+ " is : "+factorial);


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int number = sc.nextInt();
        int table = 1;
        int sum = 0;
        for(int i=1;i<=10;i++){
          table = number * i;
            System.out.println(number+"  * "+ i +" = " +table);
            sum +=table;
        }
        System.out.println(sum);





        }
    }

