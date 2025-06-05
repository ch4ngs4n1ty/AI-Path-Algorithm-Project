import java.util.*;

/**
 * Student implementation of the city.
 *
 * @author Ethan Chang
 */
public class City {

    String city;
    String state;
    double latitude;
    double longitude;
    public List<City> neighborList = new ArrayList<City>(); //list of neighbors for each city

    public City(String city, String state, double latitude, double longitude) {

        this.city = city;
        this.state = state;
        this.latitude = latitude;
        this.longitude = longitude;

    }

    public String getCity() {

        //can only return city itself, there's no spaces between city names
        return this.city;
    }

    public String getState() {

        return this.state;

    }

    public double getLat() {

        return this.latitude;

    }

    public double getLong() {

        return this.longitude;

    }

    public void getNeighbors(City neighbor) {

        neighborList.add(neighbor);

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;

        City city = (City) o;

        return city.equals(city.city);
    }

    @Override
    public int hashCode() {

        return city.hashCode();

    }

    @Override
    public String toString() {

        return city;

    }

}
