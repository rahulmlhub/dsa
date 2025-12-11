package day3;

import java.util.HashMap;

public class RomanToInteger {
    public static void main(String[] args) {
        String str = "III";
        System.out.println(romanToTnt(str));
    }
    static int romanToTnt(String str){
        HashMap<Character, Integer> hashMap = new HashMap<>();
        hashMap.put('I',1);
        hashMap.put('V',5);
        hashMap.put('X',10);
        hashMap.put('L',50);
        hashMap.put('C',100);
        hashMap.put('D',500);
        hashMap.put('M',1000);

        int ans =0;
        for (int i = 0; i < str.length(); i++) {
            if(i<str.length()-1 && hashMap.get(str.charAt(i))< hashMap.get(str.charAt(i+1))){
                ans-= hashMap.get(str.charAt(i));
            }else {
                ans+=hashMap.get(str.charAt(i));
            }
        }
    return ans;
    }
}
