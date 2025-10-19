import dao.postgresql.PostgreSqlDAOFactory;
import model.City;
import util.DatabaseManager;

public class Main {
    public static void main(String[] args) throws Exception {
        DatabaseManager db = new DatabaseManager(
                "jdbc:postgresql://localhost:5432/countries_db",
                "postgres",
                "3327"
        );

        var factory = new PostgreSqlDAOFactory(db);
        var cityDAO = factory.createCityDAO();

        City newCity = new City(
                0,
                1,
                "Kazan",
                1250000L,
                true,
                1005,
                "{\"note\":\"Republic capital\"}"
        );

        cityDAO.create(newCity);

        System.out.println("Создан город: " + newCity.getId() + " | " + newCity.getName());
    }
}
