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

}
