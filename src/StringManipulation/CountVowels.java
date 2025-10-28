package StringManipulation;

public class CountVowels {
    public static int countVowels(String value){
        int count = 0;
        char[] vowels = {'a','e','i','o','u'};
        for (int i = 0;  i < value.length() ; i++) {
            char c = value.charAt(i);
            for(char v : vowels){
                if (c == v) {
                    count++;

                }
            }


        }
        return count;
    }

    public static void main(String[] args){
        System.out.println(countVowels("justin"));
    }
}
