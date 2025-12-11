package day4;

public class ZigzagConversion {
    public static void main(String[] args) {
    String str = "PAYPALISHIRING";
        System.out.println(zigzagConversion(str,3));
    }

    static String zigzagConversion(String str , int numRow){
        if (numRow==1 || numRow >= str.length()) return str;
        StringBuilder[] rows = new StringBuilder[numRow];
        for (int i = 0; i < numRow; i++) {
            rows[i] = new StringBuilder();
        }
        int currentRow = 0;
        boolean goingDown = false;
        for (char c : str.toCharArray()){
            rows[currentRow] .append(c);
            if (currentRow == 0 || currentRow == numRow-1){
                goingDown = ! goingDown;
            }
            currentRow += goingDown? 1: -1;
        }
        StringBuilder sb = new StringBuilder();
        for (StringBuilder val : rows){
            sb.append(val);
        }

        return sb.toString();
    }
}
