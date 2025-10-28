package StringManipulation;

public class Palindrome {
    public static boolean isPalindrome(String value){
        int left = 0, right = value.length() - 1;

        while(left < right){
            if (value.charAt(left) != value.charAt(right)) {
              return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        System.out.println(isPalindrome("pep"));
    }
}
