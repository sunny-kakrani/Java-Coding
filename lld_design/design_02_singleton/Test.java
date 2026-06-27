package lld_design.design_02_singleton;


public class Test  {

    public static void main(String[] args)  {

        System.out.println(Singleton.getInstance().hashCode());
        System.out.println(Singleton.getInstance().hashCode());

    }
}
