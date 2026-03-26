// package Generic_26_03_2026;

import java.util.*;

public class demo {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int arr[]={1,2,3,4,5,2,3,4,5,6,7,8,9,10};
        for (int el : arr) {
            map.put(el, map.getOrDefault(el, 0)+1);
        }

        for (Integer key : map.keySet()) {
            System.out.println(key + ": " + map.get(key));
        }
        
        for (Integer value : map.values()) {
            System.out.println(value);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
    
}
