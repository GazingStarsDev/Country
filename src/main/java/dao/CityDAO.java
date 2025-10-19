package dao;

import model.City;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CityDAO {

    Optional<City> findById(int id) throws SQLException;

    public City create(City city) throws SQLException;

    public List<City> read() throws SQLException;

    public boolean update(City city) throws SQLException;

    public boolean delete(int id) throws SQLException;
}