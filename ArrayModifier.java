package sprint;

import java.util.ArrayList;

public class ArrayModifier {
    public static ArrayList<Double> removeElementsBetween(ArrayList<Double> list, int index1, int index2) {
        index1 = Math.max(0, Math.min(index1, list.size()));
        index2 = Math.max(0, Math.min(index2, list.size()));
        if (index1 > index2) {
            int temp = index1;
            index1 = index2;
            index2 = temp;
        }
        for (int i = index2 - 1; i >= index1; i--) {
            list.remove(i);
        }
        return list;
    }
}
