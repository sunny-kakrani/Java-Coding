/* A program to insert String objects into the TreeSet where the sorting order is of increasing length order . If two objects having same length then consider they are
in alphabetical order !*/

package core_java.collection.G_treeset;

import java.util.TreeSet;

public class Test {

    public static void main(String[] args) {

        TreeSet<String> treeSet = new TreeSet<>((s1,s2)->{

            if(s1.length()<s2.length())
                return -1;
            else if(s1.length()>s2.length())
                return +1;
            else
               return  s1.compareTo(s2);
        });
        treeSet.add("A");
        treeSet.add("ABC");
        treeSet.add("AA");
        treeSet.add("xx");
        treeSet.add("ABCD");
        treeSet.add("A");

        System.out.println(treeSet);
    }
}
