package sprint;

import java.util.ArrayList;
import java.util.List;

public class ArrayFilter {
    public int[][] filterBySum(int[][] array, int threshold) {
        List<int[]> filteredList = new ArrayList<>();

        for (int[] subArray : array) {
            int sum = 0;
            for (int num : subArray) {
                sum += num;
            }
            if (sum >= threshold) {
                filteredList.add(subArray);
            }
        }

        
        int[][] result = new int[filteredList.size()][];
        for (int i = 0; i < filteredList.size(); i++) {
            result[i] = filteredList.get(i);
        }

        return result;
    }
}