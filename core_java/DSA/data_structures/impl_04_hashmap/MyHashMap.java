package core_java.DSA.data_structures.impl_04_hashmap;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MyHashMap<K,V> {

     LinkedList<Node<K,V>>[] arr;
      int size;

    public MyHashMap(int N){

        arr = new LinkedList[N];
        for(int i =0;i<N;i++){
            arr[i]= new LinkedList<>();
        }
    }

    public int hashfn(K key){
        return Math.abs(key.hashCode())% arr.length;
    }

    public int findIndexWithInBucket(int bucketIdx , K key){
        int idx=0;
        for(Node node:arr[bucketIdx]){
            if(node.key.equals(key))
                return idx;
            idx++;
        }
        return -1;
    }
    public void put(K key , V value){
        int bucketIdx= hashfn(key);
        int idxWithInBucket= findIndexWithInBucket(bucketIdx,key);
        if(idxWithInBucket!=-1)
            arr[bucketIdx].get(idxWithInBucket).value= value;
        else{
            arr[bucketIdx].add(new Node<>(key,value));
            size++;
        }
    }

    public void remove(K key){

        int bucketIdx= hashfn(key);
        int idxWithInBucket= findIndexWithInBucket(bucketIdx,key);
        if(idxWithInBucket!=-1) {
            arr[bucketIdx].remove(idxWithInBucket);
            size--;
        }
    }

    public V get (K key){
        int bucketIdx= hashfn(key);
        int idxWithInBucket= findIndexWithInBucket(bucketIdx,key);
        if(idxWithInBucket!=-1)
            return arr[bucketIdx].get(idxWithInBucket).value;
        return null;
    }

    public List<K> keySet(){

        List<K> list = new ArrayList<>();

        for(int i =0;i<arr.length;i++){

            for(Node<K,V> node :arr[i]){
                list.add(node.key);
            }

        }
        return list;
    }

    public int size(){
        return size;
    }

    public static void main(String[] args) {
        MyHashMap<String, String> myHashMap = new MyHashMap<>(4);
        myHashMap.put("Sunny","Gwalior");
        myHashMap.put("Rohan", "Noida");
        myHashMap.put("Shubham","Pune");

        System.out.println(myHashMap.size());
        myHashMap.put("Shubham", "Gurgaon");
        myHashMap.remove("Rohit");
        System.out.println(myHashMap.size());
        System.out.println(myHashMap.get("Shubham"));
    }

}
