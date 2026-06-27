package core_java.collection.B_hashmap;

import java.util.HashMap;

public class Hashmap {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Chiranjeevi", 700);
        map.put("Balaiah", 800);
        map.put("Venkatesh", 200);
        map.put("Nagarjuna", 500);

        System.out.println(map);

        //for printing the entries in the map
        map.entrySet().forEach(entry -> System.out.println(entry.getKey() + "->" + entry.getValue()));

        //for printing the keys
        map.keySet().forEach(System.out::println);

        //for printing the values
        map.values().forEach(System.out::println);


    }


}
