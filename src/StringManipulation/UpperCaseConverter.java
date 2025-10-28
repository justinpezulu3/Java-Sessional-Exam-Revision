package StringManipulation;

public class UpperCaseConverter {
    //Static arrays for lowercase and uppercase letters

    static char[] lowerArray = {
            'a','b','c','d','e','f','g','h','i','j','k','l','m',
            'n','o','p','q','r','s','t','u','v','w','x','y','z',' '
    };

    static char[] upperArray = {
            'A','B','C','D','E','F','G','H','I','J','K','L','M',
            'N','O','P','Q','R','S','T','U','V','W','X','Y','Z',' '
    };

    public static String toUpper(String value){
        String result = "";
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);

            for (int j = 0; j < lowerArray.length; j++) {
                if (c == lowerArray[j]) {
                    result += upperArray[j];

                }

            }

        }
        return result;
    }
public  static void main(String[] args){
        String name = "cbu bioinformatics";
        System.out.println("original: " + name);
        System.out.println("Uppercase: " + toUpper(name));
}

}
