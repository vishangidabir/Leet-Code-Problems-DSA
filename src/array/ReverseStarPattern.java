package array;

public class ReverseStarPattern {
    static void reverseStarPattern() {
        for (int i = 5; i > 1; i--) {
            for (int j = 1; j < i; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }

    public static void main(String[] args) {
        System.out.println("Printing Star Pattern");
        reverseStarPattern();
    }
}
