package core_java.collection.A_instance_block;

public class Test {

    static int count = 0;

    {
        count++;
    }

    Test() {

    }

    Test(int X) {

    }

    Test(double d) {

    }

    public static void main(String[] args) {
        Test t1 = new Test();
        Test t2 = new Test(34);
        Test t3 = new Test(78.9);

        System.out.println("Number of Objects created " + count);

    }
}
