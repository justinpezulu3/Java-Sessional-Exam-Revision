package StringManipulation;

public class CapitalizeWords {
    public static String capitalizeWords(String value){
        char[] lowerArray = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        char[] upperArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

        String result = "";
        boolean newWord = true;

        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);

            if (c == ' ') {
                result+=c;
                newWord = true;

            } else if (newWord) {
                for (int j = 0; j < 26; j++) {
                    if (c == lowerArray[j]) {
                        result += upperArray[j];
                        c = 0;
                        break;

                    }
                }
                if (c != 0) {
                    result += c;
                }
                   newWord = false;
                }else {
                    result += c;

            }
        }
        return result;
    }
    public static void main(String[] args){
        System.out.println(capitalizeWords("i love java programming."));
    }
}
