package tests;

import dao.postgresql.PostgreSqlCityDAOImpl;
import model.City;
import org.junit.jupiter.api.*;
import util.DatabaseManager;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class PostgreSqlCityDAOImplTest {

    private DatabaseManager db;
    private PostgreSqlCityDAOImpl cityDAO;
    private City testCity;

    @BeforeAll
    void setup() {
        db = new DatabaseManager(
                "jdbc:postgresql://localhost:5432/countries_db",
                "postgres",
                "3327"
        );
        cityDAO = new PostgreSqlCityDAOImpl(db);

        testCity = new City(0, 1, "TestCity", 123_456L, false, 2024, "{\"note\":\"JUnit test\"}");
    }

    @Test
    @Order(1)
    void testCreate() throws SQLException {
        cityDAO.create(testCity);
        assertTrue(testCity.getId() > 0, "ID должен быть присвоен после INSERT (RETURNING id).");
    }

    @Test
    @Order(2)
    void testFindById() throws SQLException {
        Optional<City> found = cityDAO.findById(testCity.getId());
        assertTrue(found.isPresent(), "Город должен быть найден по ID");
        assertEquals("TestCity", found.get().getName());
    }

    @Test
    @Order(3)
    void testUpdate() throws SQLException {
        testCity.setPopulation(654_321L);
        boolean updated = cityDAO.update(testCity);
        assertTrue(updated, "Город должен обновиться");

        Optional<City> afterUpdate = cityDAO.findById(testCity.getId());
        assertTrue(afterUpdate.isPresent(), "После обновления запись должна существовать");
        assertEquals(654_321L, afterUpdate.get().getPopulation());
    }

    @Test
    @Order(4)
    void testRead() throws SQLException {
        List<City> cities = cityDAO.read();
        assertFalse(cities.isEmpty(), "Список городов не должен быть пустым");
    }

    @Test
    @Order(5)
    void testDelete() throws SQLException {
        boolean deleted = cityDAO.delete(testCity.getId());
        assertTrue(deleted, "Город должен быть удалён");
        assertTrue(cityDAO.findById(testCity.getId()).isEmpty(), "После удаления город не должен находиться");
    }

    @AfterAll
    void cleanup() throws SQLException {
        if (testCity != null && testCity.getId() > 0) {
            cityDAO.delete(testCity.getId());
        }
    }
}
