import java.io.*;
import java.util.*;

/**
 * To compile on CS machines do this in the terminal: ssh elc6696@glados.cs.rit.edu
 *
 * City searching by utilizing basic AI algorithms building paths such as Breadth-First-Search,
 * Depth-First-Search, and A* search.
 *
 * @author Ethan Chang
 *
 */
public class Search {
    private static Map<String, City> cityMap = new HashMap<>();

    public static void main(String[] args) throws IOException {

        if (args.length != 2) {

            System.err.println("Usage: java Search inputFile outputFile");
            System.exit(0);

        }

        setCities("city.dat");

        setEdges("edge.dat");

        try (BufferedReader in = new BufferedReader(new FileReader(args[0]))) {

            //getting start and goal city from input files
            String cityInput1 = in.readLine().trim();
            String cityInput2 = in.readLine().trim();

            City start = cityMap.get(cityInput1);
            City goal = cityMap.get(cityInput2);

            List<City> bfsPath = BFS.bfs(start,goal);
            List<City> dfsPath = DFS.dfs(start,goal);
            List<City> astarPath = ASTAR.astar(start,goal);

            //System.out.println(astarPath);

            //System.out.println(bfsPath);
            //System.out.println(dfsPath);

            StringBuilder output = new StringBuilder();

            output.append("\n");

            output.append("Breadth-First Search Results: \n");

            for (City city : bfsPath) {
                output.append(city.getCity()).append("\n");
            }

            output.append("\n");
            output.append("\n");

            output.append("Depth-First Search Results: \n");

            for (City city : dfsPath) {
                output.append(city.getCity()).append("\n");
            }

            output.append("\n");
            output.append("\n");

            output.append("A* Search Results: \n");

            for (City city : astarPath) {

                output.append(city.getCity()).append("\n");

            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {

                writer.write(output.toString());

            }

        }
    }

    public static void setCities(String filename) throws IOException {

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {

            String cityLine = in.readLine();

            while (cityLine != null) { //reads every line of city.dat file

                String fields[] = cityLine.split("\\s+");

                String cityName = fields[0];
                String stateName = fields[1];
                double latNum = Double.parseDouble(fields[2]);
                double longNum = Double.parseDouble(fields[3]);

                City city = new City(cityName, stateName, latNum, longNum);

                cityMap.put(cityName, city);

                cityLine = in.readLine(); //move to next line each iteration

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

                edgeLine = in.readLine();

            }

        }

    }

}
