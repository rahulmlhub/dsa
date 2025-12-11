package day4;

//Find the Index of the First Occurrence in a String

public class FindTheIndexofTheFirstOccurrenceInString {
    public static void main(String[] args) {
        String str = "ggusadbutsad";
        String str1 = "sad";
        System.out.println(findTheIndexOfTheFirstOccurrenceInString(str,str1));
    }
   static int findTheIndexOfTheFirstOccurrenceInString(String haystack, String needle){
        int haystcklen = haystack.length();
        int needlelen = needle.length();

        if (haystcklen< needlelen) return -1;
       for (int i = 0; i < haystcklen-needlelen; i++) {
           int j=0;
           while (j<needlelen && haystack.charAt(i+j) == needle.charAt(j)){
               j++;
           }
           if (j==needlelen){
               return i;
           }
       }
       return -1;
    }
}
