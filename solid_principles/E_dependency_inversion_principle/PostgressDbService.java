package solid_principles.E_dependency_inversion_principle;

public class PostgressDbService implements DbService {

    @Override
    public void connect() {
        System.out.println("Connecting with Postgress DB...");

    }
}
