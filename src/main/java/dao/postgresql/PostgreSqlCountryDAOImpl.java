package dao.postgresql;

import dao.CountryDAO;
import model.Country;
import util.DatabaseManager;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PostgreSqlCountryDAOImpl implements CountryDAO {

    DatabaseManager db;

    public PostgreSqlCountryDAOImpl(DatabaseManager db) {
        this.db = db;
    }

    @Override
    public Optional<Country> findById(int id) throws SQLException {
        String sql = "SELECT * FROM countries WHERE id = ?";

        try (var ps = db.getConnection().prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(Country.fromResultSet(rs));
                } else return Optional.empty();

            }
        }
    }

    @Override
    public Country create(Country country) throws SQLException {
        final String sql = """
                INSERT INTO countries (name, iso2, population)
                VALUES (?, ?, ?)
                RETURNING id
                """;
        try (var ps = db.getConnection().prepareStatement(sql)) {
            ps.setString(1, country.getName());
            ps.setString(2, country.getIso2());
            ps.setLong(3, country.getPopulation());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    country.setId(rs.getInt(1));
                    return country;
                }
                return null;
            }
        }
    }

    @Override
    public List<Country> read() throws SQLException {
        final String sql = "SELECT * FROM countries";
        List<Country> list = new ArrayList<>();
        try (var st = db.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(Country.fromResultSet(rs));
            }
        }
        return list;
    }

    @Override
    public boolean update(Country country) throws SQLException {
        final String sql = """
                UPDATE countries
                SET name = ?, iso2 = ?, population = ?
                WHERE id = ?
                """;
        try (var ps = db.getConnection().prepareStatement(sql)) {
            ps.setString(1, country.getName());
            ps.setString(2, country.getIso2());
            ps.setLong(3, country.getPopulation());
            ps.setInt(4, country.getId());
            return ps.executeUpdate() != 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        final String sql = "DELETE FROM countries WHERE id = ?";
        try (var ps = db.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() != 0;
        }
    }
}