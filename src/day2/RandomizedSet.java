package day2;


import java.util.ArrayList;
import java.util.Random;

//Insert Delete GetRandom O(1) || Implement Class with O(1) Time
public class RandomizedSet{


    ArrayList<Integer> list ;

    public RandomizedSet(){
        list = new ArrayList<>();
    }

    public boolean insert(int val){
        if (list.contains(val)){
            return false;
        }
        list.add(val);
        return true;
    }

    public boolean remove(int val){
        if (!list.contains(val)){
            return false;
        }
        list.remove(Integer.valueOf(val));
        return true;
    }

    public int getRandom(int val){

        Random random = new Random();
        return list.get(random.nextInt(list.size()));
    }
    public static void main(String[] args) {

    }
}
