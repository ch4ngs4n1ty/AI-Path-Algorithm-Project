import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Array;
import java.util.*;

/**
 *
 *
 */
public class Search {
    private static Map<String, City> cityMap = new HashMap<>();

    //private static Map<City, ArrayList<City>> cityGraph = new HashMap<>();

    //private static List<City> cityList = new ArrayList<>();

    public static void main(String[] args) throws IOException {

            setCities("city.dat");
            setEdges("edge.dat");

            Scanner scanner = new Scanner(System.in);

            System.out.print("Input the start city: ");
            String cityInput1 = scanner.nextLine().trim();

            System.out.print("Input the goal city: ");
            String cityInput2 = scanner.nextLine().trim();

            City start = cityMap.get(cityInput1);
            City goal = cityMap.get(cityInput2);

            List<City> bfsPath = BFS.bfs(start,goal);

            System.out.println(bfsPath);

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

    public static void setEdges(String filename) throws IOException {

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {

            in.readLine(); //skip two empty spaces on the top of edge.dat file
            in.readLine();

            String edgeLine = in.readLine();

            while (edgeLine != null) {

                String fields[] = edgeLine.split("\\s+");

                String city1 = fields[0]; //city 1
                String city2 = fields[1]; //city 2

                City cit1 = cityMap.get(city1);

                City cit2 = cityMap.get(city2);

                cit1.addNeighbors(cit2);
                cit2.addNeighbors(cit1);

                /**
                if (!cityGraph.containsKey(cit1)) {

                    ArrayList<City> individualList = new ArrayList<>();

                    cityGraph.put(cit1, individualList);

                }

                cityGraph.get(cit1).add(cit2);

                if (!cityGraph.containsKey(cit2)) {

                    ArrayList<City> individualList = new ArrayList<>();

                    cityGraph.put(cit2, individualList);

                }

                cityGraph.get(cit2).add(cit1);
                //System.out.println(city1 + " " + city2);

                 */
                edgeLine = in.readLine();

            }

            /*
            for (Map.Entry<City, List<City>> entry : cityGraph.entrySet()) {

                System.out.println("Key: " + entry.getKey().toString() + ", Value: " + entry.getValue().toString());

            }


            System.out.println("Full City Graph:");
            for (City city : cityMap.values()) {
                System.out.print(city.toString() + ": ");
                List<City> neighbors = city.getNeighbors();
                System.out.println(neighbors);
                for (City neighbor : neighbors) {
                    System.out.print(neighbor.toString() + " ");
                }
                System.out.println();


                */
        }

    }

}
