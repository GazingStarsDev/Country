package dao.postgresql;

import dao.CityDAO;
import dao.CountryDAO;
import dao.DAOFactory;
import util.DatabaseManager;

public class PostgreSqlDAOFactory implements DAOFactory {

    private final DatabaseManager db;

    public PostgreSqlDAOFactory(DatabaseManager db) {
        this.db = db;
    }

    @Override
    public CityDAO createCityDAO() {
        return new PostgreSqlCityDAOImpl(db);
    }

    @Override
    public CountryDAO createCountryDAO() {
        return new PostgreSqlCountryDAOImpl(db);
    }
}