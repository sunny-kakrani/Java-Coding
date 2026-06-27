package lld_design.design_02_singleton;

public class Singleton {

    private static Singleton s = null;

    private Singleton() {

    }
    public static Singleton getInstance(){

        if(s==null){
            synchronized (Singleton.class){
                if(s==null){
                    s= new Singleton();
                }
            }
        }
        return s;

    }

}

