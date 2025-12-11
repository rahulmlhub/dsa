package day3;

public class LengthOfLastWord {
    public static void main(String[] args) {
        System.out.println(lengthOfLastWord("Hello World"));
    }
    static int lengthOfLastWord(String str){
         str = str.trim();
        int length=0;

        for (int i = str.length()-1; i >=0; i--) {
            if (str.charAt(i) != ' '){
                length++;
            }else break;
        }
        return length;
    }
}
