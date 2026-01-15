package array;

public class StarPatternExampleRefactoring {
    static void starPattern(int row) {
        if(row>0) {
            starPattern(row - 1);
            for (int i = row; i > 0; i--) {
                System.out.print("*");
            }
            System.out.println(" ");
        }

    }
    public static void main(String[] args) {
        System.out.println("Printing Star Pattern");
        int r = 4;
        starPattern(r);
    }
}
