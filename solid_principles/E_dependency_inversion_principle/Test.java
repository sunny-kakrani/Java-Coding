package solid_principles.E_dependency_inversion_principle;

public class Test{

    public static void main(String[] args) {

        DbService mysqlDbService = new MySqlDbService();
        DbService postgressDbService = new PostgressDbService();

        OrderService orderService1 = new OrderService(mysqlDbService);

        OrderService orderService2 = new OrderService(postgressDbService);

    }
}
