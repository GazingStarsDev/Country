package tests;

import dao.CountryDAO;
import dao.postgresql.PostgreSqlCountryDAOImpl;
import model.Country;
import org.junit.jupiter.api.*;
import util.DatabaseManager;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class PostgreSqlCountryDAOImplTest {

    PostgreSqlCountryDAOImpl countryDAO;
    Country testCountry;

    @BeforeAll
    public void setup() {
        DatabaseManager db = new DatabaseManager(
                "jdbc:postgresql://localhost:5432/countries_db",
                "postgres",
                "3327");
        countryDAO = new PostgreSqlCountryDAOImpl(db);

        testCountry = new Country(0, "Germany", "Ge", 85000000L);
    }

    @Test
    @Order(1)
    public void testCreate() throws SQLException {
        countryDAO.create(testCountry);
        assertTrue(testCountry.getId() > 0, "ID должен быть присвоен после INSERT (RETURNING id).");
    }

    @Test
    @Order(2)
    void testFindById() throws SQLException {
        Optional<Country> found = countryDAO.findById(testCountry.getId());
        assertTrue(found.isPresent(), "Страна должна быть найдена по ID");
        assertEquals(testCountry.getName(), found.get().getName());
        assertEquals(testCountry.getIso2(), found.get().getIso2());
    }

    @Test
    @Order(3)
    void testUpdate() throws SQLException {
        testCountry.setPopulation(86_000_000L);
        boolean updated = countryDAO.update(testCountry);
        assertTrue(updated, "Страна должна обновиться");

        Optional<Country> afterUpdate = countryDAO.findById(testCountry.getId());
        assertTrue(afterUpdate.isPresent(), "После обновления запись должна существовать");
        assertEquals(86_000_000L, afterUpdate.get().getPopulation());
    }

    @Test
    @Order(4)
    void testRead() throws SQLException {
        List<Country> countries = countryDAO.read();
        assertFalse(countries.isEmpty(), "Список стран не должен быть пустым");
        assertTrue(
                countries.stream().anyMatch(c -> c.getId() == testCountry.getId()),
                "Список должен содержать созданную тестовую страну"
        );
    }

    @Test
    @Order(5)
    void testDelete() throws SQLException {
        boolean deleted = countryDAO.delete(testCountry.getId());
        assertTrue(deleted, "Страна должна быть удалена");
        assertTrue(countryDAO.findById(testCountry.getId()).isEmpty(), "После удаления страна не должна находиться");
    }

    @AfterAll
    void cleanup() throws SQLException {
        if (testCountry != null && testCountry.getId() > 0) {
            countryDAO.delete(testCountry.getId());
        }
    }
}
