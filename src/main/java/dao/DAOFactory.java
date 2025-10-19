package dao;

import util.DatabaseManager;

public interface DAOFactory {
    CityDAO createCityDAO();
    CountryDAO createCountryDAO();
}