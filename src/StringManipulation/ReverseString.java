package StringManipulation;

public class ReverseString {
    public static String reverse(String value){
        String result = "";
        for (int i = value.length() - 1; i >= 0 ; i--) {
            result+=value.charAt(i);

        }
        return result;
    }
    public static void main(String[] args){
        System.out.println(reverse("Justin"));
    }
}
