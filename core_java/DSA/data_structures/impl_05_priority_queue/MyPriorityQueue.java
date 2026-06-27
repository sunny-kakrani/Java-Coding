package core_java.DSA.data_structures.impl_05_priority_queue;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MyPriorityQueue {

    public static void main(String[] args) {

        String s  = "aabcbcdbba";
        int k = 2;

        HashMap<Character,Integer> map = new HashMap<>();

        int i =0;
        int j = 0;
        int n = s.length();

        int ans = 0;

        while(j<n){

            map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0)+1);

            if(map.size()>k){

                while(map.size()>k){

                    map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)-1);
                    if(map.get(s.charAt(i))==0)
                        map.remove(s.charAt(i));
                    i++;
                }
            }

            if(map.size()<=k){
                ans +=j-i+1;


            }
            j++;

        }

        System.out.println(ans);


    }

}
