package solid_principles.E_dependency_inversion_principle;

public class OrderService {

    private DbService dbService;

    public OrderService(DbService dbService){
        this.dbService=dbService;
    }
}
