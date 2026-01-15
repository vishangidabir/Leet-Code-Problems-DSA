package array;

public class MaximumNumberOfArray {
    public static void main(String[] args) {
        int[] array1 = {4, 7, 11, 8,1,12};
        int maxNumbers = array1[0] ;
        boolean isMaximumNumbers = false;
        for(int i = 0 ; i<array1.length; i++){
                if(array1[i] > maxNumbers){
                    maxNumbers = array1[i];
                }
            }
        System.out.println("Maximum numbers is : "+ maxNumbers);
    }
}

