package array;

public class ArraySimpleProgram {
    public static void main(String[] args) {


        //q1
        /*float [] marks = {1.2f,2.3f,3.4f,4.5f,5.6f};
        float sum = 0;
        for(float mark : marks){
            sum += mark;
        }
        System.out.println("The sum of the marks is: " + sum);
        */

        //Q2
        /*Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number :");
        int number = scanner.nextInt();
        int [] arr = {1,2,3,4,5};
        boolean isAnArrauy = false;
        for(int element : arr) {
            if (element == number) {
            isAnArrauy = true;
            break;
            }
        }
        if (isAnArrauy) {
            System.out.println("The " + number + " is present an array.");
        }else {
            System.out.println("The " + number + " is not present an array.");
        }
        */

        //Q3
        /*float [] marks = {1.2f,2.3f,3.4f,4.5f,5.6f};
        float sum = 0;
        for(float mark : marks){
            sum += mark;
        }
        System.out.println("The value of average is: " + sum/marks.length);
        */

        //Q4
        /*int [][] array1 =  {{1,2,3},
                            {4,5,6}};
        int [][] array2 =  {{9,8,7},
                            {6,5,4}};
        int [][] result = {{0,0,0},
                            {0,0,0}};
        for(int i = 0 ; i < array1.length ; i++){
            for(int j = 0 ; j < array1[i].length ; j++){
                result[i][j] = array1[i][j] + array2[i][j];
                System.out.print(result[i][j] + " ");
            }
            System.out.println(" ");
        }
        */


        //Q5
        int [] array1 =  {1,2,3,4,5,6};
        for (int i = 0; i < array1.length; i++) {
            System.out.println(array1[i]);
        }
        for (int i =array1.length ; i > 0; i--) {
            System.out.println(array1[i]);
        }


    }
}