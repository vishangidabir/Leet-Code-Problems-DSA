package array;

public class ReverseStarPatternRefactoring {
    static void reverseStarPattern(int row) {
        if(row>0) {
            for (int i = row; i > 0; i--) {
                System.out.print("*");
            }
            System.out.println(" ");
            reverseStarPattern(row - 1);
        }

    }

    public static void main(String[] args) {
        System.out.println("Printing Star Pattern");
        int r = 4;
        reverseStarPattern(r);
    }
}
