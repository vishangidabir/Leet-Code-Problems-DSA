package array;

public class AverageOfPassingArguments {

    static float averageOfPassingArguments(float ... passingArray) {
        float sum = 0;
        for (float element : passingArray) {
            sum += element;
        }
        float average = sum / passingArray.length;
        return average;
    }

    public static void main(String[] args) {
        System.out.println(averageOfPassingArguments(5,6));
        System.out.println(averageOfPassingArguments(12.2f,40.67f,30.1f,67.89f));
    }


}
