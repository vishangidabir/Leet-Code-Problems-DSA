package array;

public class SortedArray {
    public static void main(String[] args) {
        int[] array1 = {23,18,10,8,5,2,1};
        boolean isSorted = true;
        for(int i = 0 ; i<array1.length-1; i++){
            if(array1[i] > array1[i+1]){
                isSorted = false;
            }
        }
        if(isSorted) {
            System.out.println("Array is sorted");
        }
        else{
            System.out.println("Array is not sorted");

        }

    }
}
