package day5;

public class Subsequence {
    public static void main(String[] args) {
        String str="abc";
        String str1="ahbgdc";
        String str3="axc";
        String str4="ahbgdc";
        System.out.println(subsequence(str3,str4));

    }
   static boolean subsequence(String str1, String str2){
        int l1 = str1.length();
        int l2 = str2.length();
        int i=0, j=0;
        if (l1> l2) return false;
        if (l1==0) return true;

        while (i<l1 && j<l2 ){
            if (str1.charAt(i)== str2.charAt(j)){
                i++;
            }
            j++;
        }
        if (i==l1){
            return true;
        }
    return false;
   }
}
