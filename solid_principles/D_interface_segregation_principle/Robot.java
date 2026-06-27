package solid_principles.D_interface_segregation_principle;

public class Robot implements Workable{

    @Override
    public void work() {
        System.out.println("Robot is Working");
    }
}
