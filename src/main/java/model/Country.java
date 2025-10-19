package model;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Country {
    private int id;
    private String name;
    private String iso2;
    private long population;

    public Country() {
    }


    public Country(int id, String name, String iso2, long population) {
        this.id = id;
        this.name = name;
        this.iso2 = iso2;
        this.population = population;
    }

    public static Country fromResultSet(ResultSet rs) throws SQLException {
        Country c = new Country();
        c.id = rs.getInt("id");
        c.name = rs.getString("name");
        c.iso2 = rs.getString("iso2");
        c.population = rs.getLong("population");

        return c;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIso2() {
        return iso2;
    }

    public void setIso2(String iso2) {
        this.iso2 = iso2;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }
}