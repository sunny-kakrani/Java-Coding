package core_java.collection.C_hashcode_equals;

public class HashcodeAndEquals {

    public static void main(String[] args) {

        Student s1 = new Student(101,"sunny");
        Student s2 = new Student(101,"sunny");

        // Case 1: When we are not overriding hashCode() and equals() method

       /* System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());*/

        //Case 2 : When we are overriding hashCode() and equals() method

       /* System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode()); */

        // Case 3 : When we are overriding hashCode() method only

        /*System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());*/

        // Case 4 : When we are overriding equals() method only

       /* System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());*/

        // --------------------Putting Objects into HashMap_________________ //

        // Case A : When we are not overriding hashCode() and equals() method
       /* HashMap<Student,Integer> studentMarksMap= new HashMap<>();
        studentMarksMap.put(s1,99);
        studentMarksMap.put(s2,85);

        System.out.println(studentMarksMap.size());
        System.out.println(studentMarksMap);*/


        // Case B : When we are overriding hashCode() and equals() method

        /*HashMap<Student,Integer> studentMarksMap2= new HashMap<>();
        studentMarksMap2.put(s1,99);
        studentMarksMap2.put(s2,85);

        System.out.println(studentMarksMap2.size());
        System.out.println(studentMarksMap2);*/

        // Case C : When we are overriding hashCode() method only

       /* HashMap<Student,Integer> studentMarksMap3= new HashMap<>();
        studentMarksMap3.put(s1,99);
        studentMarksMap3.put(s2,85);

        System.out.println(studentMarksMap3.size());
        System.out.println(studentMarksMap3);*/

        // Case D : When we are overriding equals() method only

        /*HashMap<Student,Integer> studentMarksMap4= new HashMap<>();
        studentMarksMap4.put(s1,99);
        studentMarksMap4.put(s2,85);

        System.out.println(studentMarksMap4.size());
        System.out.println(studentMarksMap4);
*/

    }


}
