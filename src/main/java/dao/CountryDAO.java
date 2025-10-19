package dao;

import model.City;
import model.Country;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CountryDAO {

    Optional<Country> findById(int id) throws SQLException;

    public Country create(Country country) throws SQLException;

    public List<Country> read() throws SQLException;

    public boolean update(Country country) throws SQLException;

    public boolean delete(int id) throws SQLException;
}