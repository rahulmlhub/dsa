package day3;

public class GasStation {
    public static void main(String[] args) {

    }

    static int canCompleteCircuit(int[] gas, int[] cast){
        int totalGas = 0;
        int totaCost=0;
        for (int i = 0; i < gas.length; i++) {
            totalGas+= gas[i];
            totaCost+= cast[i];
        }
        if (totaCost>totalGas){
            return -1;
        }

        int pos =0;
        int sum=0;
        for (int i = 0; i < gas.length; i++) {
            sum+= gas[i]-cast[i];
            if (sum>0){
                sum=0;
                pos=i+1;
            }
        }
        

        return pos;
    }
}
