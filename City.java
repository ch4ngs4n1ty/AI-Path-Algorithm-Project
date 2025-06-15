import java.util.*;

import static java.lang.Math.sqrt;

/**
 * Student implementation of the city.
 * This class represents each individual city node in graph map
 * for path finding algorithms.
 *
 * Each city will contain city name, state, latitude, longitude,
 * and neighboring cities. Provides helper functions to get
 * city attributes and being able to calculate straight-line distance.
 *
 * @author Ethan Chang
 */
public class City {

    /** The city name */
    private String city;
    /** The state name */
    private String state;
    /** Latitude of city map */
    private double latitude;
    /** Longitude of city map */
    private double longitude;
    private ArrayList<City> neighborList; //list of neighbors for each city

    /**
     * City constructor representing each individual city.
     *
     * @param city name of city
     * @param state name of state
     * @param latitude number of latitude
     * @param longitude number of lonitude
     */
    public City(String city, String state, double latitude, double longitude) {

        this.city = city;
        this.state = state;
        this.latitude = latitude;
        this.longitude = longitude;

        this.neighborList =  new ArrayList<City>();

    }

    /**
     * Returns name of city
     *
     * @return string of city name
     */
    public String getCity() {

        //can only return city itself, there's no spaces between city names
        return this.city;
    }

    /**
     * Return state of city
     *
     * @return string of state name
     */
    public String getState() {

        return this.state; //probably won't be needed for this project

    }

    /**
     * Return latitude of city
     *
     * @return double integer of latitude
     */
    public double getLat() {

        return this.latitude;

    }

    /**
     * Return longitude of city
     *
     * @return double integer of longitude
     */
    public double getLon() {

        return this.longitude;

    }

    /**
     * Calculates the distance between two cities.
     * Additionally, it represents h(n) of A* algorithm.
     *
     * @param a first city
     * @param b second city
     * @return straight-line distance between city a and b multiplied by 100
     */
    public static double getDist(City a, City b) { //represents the h(n) of the A* formula

        double distance = sqrt(Math.pow(a.getLat() - b.getLat(), 2) + Math.pow(a.getLon() - b.getLon(), 2)) * 100;

        return distance;

    }

    /**
     * Adds a city to city's neighbor list from city edge files.
     *
     * @param city neighbor city that is added
     */
    public void addNeighbors(City city) {

        neighborList.add(city);

    }

    /**
     * List of neighboring city
     *
     * @return ArrayList of neighboring cities
     */
    public ArrayList<City> getNeighbors() {

        return this.neighborList;

    }

    /**
     * Checks if this city is equal to another City object.
     * If equal then objects are equal.
     *
     * @param o object to compare city with
     * @return true if other object matches City or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;

        City other = (City) o;

        return this.city.equals(other.city);
    }

    /**
     * Hash code for specific city
     *
     * @return hash code of City object
     */
    @Override
    public int hashCode() {

        return city.hashCode();

    }

    /**
     * String representation of city
     *
     * @return string of city name
     */
    @Override
    public String toString() {

        return city;

    }

}
