package day5;

public class ValidPalindrome {
    public static void main(String[] args) {
        String str =  "A man ,A plan, a canal: Panama";
        System.out.println(validPalindrome(str));
    }

   static boolean validPalindrome(String str){
         str = str.toLowerCase();
         str = str.replaceAll("[^a-z0-9]", "");
        int n= str.length();
        for (int i = 0; i < n/2; i++) {
            if (str.charAt(i)!=str.charAt(n-1-i)){
                return false;
            }

        }
        return true;
    }
}
