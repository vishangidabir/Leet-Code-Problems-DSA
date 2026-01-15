package array;

public class MinimumNumbers {
    public static void main(String[] args) {
        int[] array1 = {4, 7, 11, 8,1,12};
        int minNumbers = array1[0] ;
        boolean isMaximumNumbers = false;
        for(int i = 0 ; i<array1.length; i++){
            if(array1[i] < minNumbers){
                minNumbers = array1[i];
            }
        }
        System.out.println("Minimum numbers is : "+ minNumbers);
    }
}
