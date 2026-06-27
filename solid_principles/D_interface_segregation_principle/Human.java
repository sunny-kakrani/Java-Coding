package solid_principles.D_interface_segregation_principle;

public class Human implements Workable,Eatable{
    @Override
    public void eat() {

        System.out.println("Human is Eating");
    }

    @Override
    public void work() {
        System.out.println("Human is Working");
    }
}
