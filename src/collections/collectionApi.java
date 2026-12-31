package collections;

import java.util.HashMap;

public class collectionApi {
    static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1,"Golu");
        map.put(2,"Bholu");
        map.put(3,"Dholu");
        map.put(4,"Molu");
        map.put(5,"Arya");

//        System.out.println(map);
//        System.out.println(map.containsKey(1));

        //Iterate over keys
        for (int key : map.keySet()){
            System.out.println(key +" - " +map.get(key));
        }

        //Iterate over values
        for (String value : map.values()){
            System.out.println(value);
        }

    }
}
