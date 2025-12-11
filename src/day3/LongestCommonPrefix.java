package day3;

public class LongestCommonPrefix {

    public static void main(String[] args) {
        String[] str = {"flower","flow","flight"};
        System.out.println(longestCommonPrefix(str));
    }
    
    static String longestCommonPrefix(String[] str){
        int n = str.length;
        if (n==0){
            return "";
        }
        String s = str[0];
        int res=s.length();
        for (int i = 1; i < str.length; i++) {
            String s1 = str[i];
            int j=0;
            int count=0;
            while (j<s.length() && j<s1.length()){
                if (s.charAt(j)==s1.charAt(j)){
                    count++;
                }else {
                    break;
                }
                j++;
            }
            if (count<res){
                res=count;
            }
        }

        return str[0].substring(0,res);
    }
}
