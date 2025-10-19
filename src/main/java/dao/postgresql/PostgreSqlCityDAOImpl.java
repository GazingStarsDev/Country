package dao.postgresql;

import dao.CityDAO;
import model.City;
import util.DatabaseManager;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PostgreSqlCityDAOImpl implements CityDAO {

    private final DatabaseManager db;
    private static City testCity;

    public PostgreSqlCityDAOImpl(DatabaseManager db) {
        this.db = db;
    }

    @Override
    public Optional<City> findById(int id) throws SQLException {

        String sql = "SELECT * FROM cities WHERE id = ?";
        try (var statement = db.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(City.fromResultSet(rs));
                } else return Optional.empty();

            }
        }
    }

    @Override
    public City create(City c) throws SQLException {

        String sql = """
                INSERT INTO cities (country_id, name, population, is_capital, founded_year, extra)
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING id
                """;

        try (var ps = db.getConnection().prepareStatement(sql)) {
            ps.setInt(1, c.getCountryId());
            ps.setString(2, c.getName());
            ps.setLong(3, c.getPopulation());
            ps.setBoolean(4, c.isCapital());
            ps.setInt(5, c.getFoundedYear());
            ps.setObject(6, c.getExtra(), java.sql.Types.OTHER);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c.setId(rs.getInt(1));
                    return c;
                }
                return null;
            }
        }
    }

    @Override
    public List<City> read() throws SQLException {
        String sql = "SELECT * from cities";
        List<City> cities = new ArrayList<>();
        try (var st = db.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                cities.add(City.fromResultSet(rs));
            }
            return cities;
        }
    }

    @Override
    public boolean update(City c) throws SQLException {

        String sql = """
                UPDATE cities
                SET country_id = ?, name = ?, population = ?, is_capital = ?, founded_year = ?, extra = ?
                WHERE id = ?
                """;

        try (var ps = db.getConnection().prepareStatement(sql)) {
            ps.setInt(1, c.getCountryId());
            ps.setString(2, c.getName());
            ps.setLong(3, c.getPopulation());
            ps.setBoolean(4, c.isCapital());
            ps.setInt(5, c.getFoundedYear());
            ps.setObject(6, c.getExtra(), java.sql.Types.OTHER);
            ps.setInt(7, c.getId());
            return ps.executeUpdate() != 0;
        }

    }

    @Override
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM cities where id = ?";

        try (var ps = db.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() != 0;

        }
    }
}