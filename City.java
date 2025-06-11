import java.util.*;

import static java.lang.Math.sqrt;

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
    private ArrayList<City> neighborList; //list of neighbors for each city

    public City(String city, String state, double latitude, double longitude) {

        this.city = city;
        this.state = state;
        this.latitude = latitude;
        this.longitude = longitude;

        this.neighborList =  new ArrayList<City>();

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

    public double getLon() {

        return this.longitude;

    }

    public static double getDist(City a, City b) { //represents the h(n) of the A* formula

        double distance = sqrt(Math.pow(a.getLat() - b.getLat(), 2) + Math.pow(a.getLon() - b.getLon(), 2)) * 100;

        return distance;

    }

    public void addNeighbors(City city) {

        neighborList.add(city);

    }

    public ArrayList<City> getNeighbors() {

        return this.neighborList;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;

        City other = (City) o;

        return this.city.equals(other.city);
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
