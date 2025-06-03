import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
 *
 *
 */
public class Search {
    private static Map<String, City> cityMap = new HashMap<>();

    public static void main(String[] args) throws IOException {

            setCities("city.dat");
            //setEdges("edge.dat");

    }

    public static void setCities(String filename) throws IOException {

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {

            String cityLine = in.readLine();

            while (cityLine != null) { //reads every line of city.dat file

                //System.out.println(cityLine);

                String fields[] = cityLine.split("\\s+");

                String cityName = fields[0];
                String stateName = fields[1];
                double latNum = Double.parseDouble(fields[2]);
                double longNum = Double.parseDouble(fields[3]);

                City city = new City(cityName, stateName, latNum, longNum);

                cityMap.put(cityName, city);

                cityLine = in.readLine(); //move to next line each iteration

                //System.out.println(cityName);
                //System.out.println(stateName);
                //System.out.println(latNum);
                //System.out.println(longNum);

            }
        }
    }
}
