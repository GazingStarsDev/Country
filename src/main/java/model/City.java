package model;

import java.sql.ResultSet;
import java.sql.SQLException;

public class City {
    private int id;
    private int countryId;
    private String name;
    private long population;
    private boolean isCapital;
    private int foundedYear;
    private String extra;

    public City() {
    }


    public City(Integer id, Integer countryId, String name, Long population, Boolean isCapital, Integer foundedYear, String extra) {
        this.id = id;
        this.countryId = countryId;
        this.name = name;
        this.population = population;
        this.isCapital = isCapital;
        this.foundedYear = foundedYear;
        this.extra = extra;
    }


    public static City fromResultSet(ResultSet rs) throws SQLException {
        City nCity = new City();

        nCity.setId(rs.getInt("id"));
        nCity.setCountryId(rs.getInt("country_id"));
        nCity.setName(rs.getString("name"));
        nCity.setPopulation(rs.getLong("population"));
        nCity.setCapital(rs.getBoolean("is_capital"));
        nCity.setFoundedYear(rs.getInt("founded_year"));
        nCity.setExtra(rs.getString("extra"));

        return nCity;
    }


    public int getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getExtra() {
        return extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(int foundedYear) {
        this.foundedYear = foundedYear;
    }

    public boolean isCapital() {
        return isCapital;
    }

    public void setCapital(boolean capital) {
        isCapital = capital;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }
}