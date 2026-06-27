package lld_design.design_01_immutability;

public class Immutable {

    private final int val;

    Immutable(int val ){
        this.val =val;
    }

    public Immutable modify(int val){

        if(this.val==val)
            return this;
        return new Immutable(val);
    }

    public static void main(String[] args) {

        Immutable obj1= new Immutable(10);
        Immutable obj2=obj1.modify(10);
        System.out.println(obj1==obj2);

        Immutable obj3= obj1.modify(23);
        System.out.println(obj1==obj3);
    }

}
