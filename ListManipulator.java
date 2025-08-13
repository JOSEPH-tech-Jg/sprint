package sprint;

import java.util.List;
import java.util.ArrayList;

public class ListManipulator {

    public List<String> manipulateList(List<String> list) {
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
            list.add("first");
            return list;
        }

        
        if (list.size() == 2 && "first".equals(list.get(0)) && "last".equals(list.get(1))) {
            list = new ArrayList<>();
            list.add("first");
            return list;
        }

        
        list.remove(list.size() - 1);

        
        if (!list.isEmpty()) {
            list.set(list.size() - 1, "The size of the list is " + list.size());
        }

        
        list.add("last");

        
        list.set(0, "first");

        return list;
    }
}

     

       

