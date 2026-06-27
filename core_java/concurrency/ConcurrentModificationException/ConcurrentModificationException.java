package core_java.concurrency.ConcurrentModificationException;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentModificationException {

    private static ConcurrentHashMap<String,Integer> map = new ConcurrentHashMap<>();

    public static void main(String[] args) throws InterruptedException {

        map.put("sunny",80);
        map.put("bunny",90);
        map.put("chinny",100);

        Runnable r1=()->{

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {

            }
            System.out.println("Child Thread updating map");
            map.put("jyoti",95);
        };

        new Thread(r1).start();

        Set<String> keys=map.keySet();
        Iterator<String> iterator = keys.iterator();

        while(iterator.hasNext()){

            String key=(String)iterator.next();
            System.out.println("main thread iterating map and current entry is " +key +"->"+map.get(key));
            Thread.sleep(3000);
        }

        System.out.println(map);
    }
}
