package string;

public class PalidromeString {
    public static void main(String[] args) {
        String str = "abba";

        System.out.println(isPalindrome(str));
    }

    static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
