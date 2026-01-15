package array;

public class StarPatternExample {
    static void starPatternExample() {
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < row; col++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        System.out.println("Print Star Pattern :");
        starPatternExample();
    }
}
