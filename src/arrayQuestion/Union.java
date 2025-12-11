package arrayQuestion;

import java.util.*;

public class Union {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 4, 5, 5};
        int[] arr2 = {2, 3, 5, 6};

        int[] result = unionFromSortedArray(arr1, arr2);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    static int[] unionFromSortedArray(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i = 0, j = 0;

        List<Integer> unionList = new ArrayList<>();

        while (i < n1 && j < n2) {
            int a = arr1[i];
            int b = arr2[j];

            if (a < b) {
                addIfNotExists(unionList, a);
                i++;
            } else if (a > b) {
                addIfNotExists(unionList, b);
                j++;
            } else {
                addIfNotExists(unionList, a);
                i++;
                j++;
            }
        }

        while (i < n1) {
            addIfNotExists(unionList, arr1[i++]);
        }

        while (j < n2) {
            addIfNotExists(unionList, arr2[j++]);
        }

        return unionList.stream().mapToInt(x -> x).toArray();
    }

    // Ensures uniqueness
    private static void addIfNotExists(List<Integer> list, int value) {
        if (list.isEmpty() || list.get(list.size() - 1) != value) {
            list.add(value);
        }
    }
}
