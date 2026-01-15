package array;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int len = arr.length;
        int temp;
        int mid = Math.floorDiv(arr.length , 2);
        System.out.println(arr[mid]);
        for(int i = 0 ; i < mid ; i++){
            // swap the element a[i] and a[l-1-i]
            temp = arr[i];
            arr[i] = arr[len - i - 1];
            arr[len - i - 1] = temp;
        }
        System.out.println("\"Reversed Array\"");
        for (int element : arr) {
            System.out.print( element + " ");
        }
    }
}
