import java.io.*;
import java.util.*;

/**
 * To compile on CS machines do this in the terminal: ssh elc6696@glados.cs.rit.edu
 * Token to pull from GitHub: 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
 *
 * Search class for finding paths between cities using AI algorithms.
 * This class reads data, then finds and outputs paths between a specified start
 * and goal city using three different algorithms such as
 * Breadth-First Search, Depth-First Search, and A* Search.
 * It outputs each path, the number of hops, and the total distance.
 * Additionally, handles standard input, output, and error cases such as missing files or invalid cities.
 *
 * @author Ethan Chang
 */
public class Search {
    private static Map<String, City> cityMap = new HashMap<>(); //stores the string and object of city

    /**
     * The main program that reads the city and edge data from .dat files,
     * then reads the start and goal cities from the input file.
     * Executes BFS, DFS, and A* algorithms to find paths,
     * calculates the number of hops and total distance for each, and writes
     * the results to the output file by using reader and writer.
     * Plus, it handles standard input, output, and error cases such as missing files or invalid cities.
     *
     * @param args the command-line arguments: input file and output file
     * @throws IOException if an error occurs reading or writing files
     **/
    public static void main(String[] args) throws IOException {

        if (args.length != 2) {

            System.err.println("Usage: java Search inputFile outputFile");
            System.exit(0);

        }

        try { //Make sure setCities uses city.dat file

            setCities("city.dat");

        } catch (FileNotFoundException e) {

            System.err.println("File not found: city.dat");
            System.exit(0);

        }
        try { //Make sure setEdges uses edge.dat file

            setEdges("edge.dat");

        } catch (FileNotFoundException e) {

            System.err.println("File not found: edge.dat");
            System.exit(0);

        }

        BufferedReader in;

        try {

            if (args[0].equals("-")) {

                in = new BufferedReader(new InputStreamReader(System.in));

            } else {

                in = new BufferedReader(new FileReader(args[0]));

            }

        } catch (FileNotFoundException e) {

            System.err.println("File not found: " + args[0]);
            System.exit(0);
            return; //Without return, java compiler will complain and errors pop up

        }

        //Getting start and goal city from input files
        String cityInput1 = in.readLine().trim();
        String cityInput2 = in.readLine().trim();

        if (!cityMap.containsKey(cityInput1)) { //Makes sure starting city is found

            System.err.println("No such city: " + cityInput1);
            System.exit(0);


        } else if (!cityMap.containsKey(cityInput2)) { //Makes sure finish city is found

            System.err.println("No such city: " + cityInput2);
            System.exit(0);

        }

        City start = cityMap.get(cityInput1);
        City goal = cityMap.get(cityInput2);

        List<City> bfsPath = BFS.bfs(start, goal); //BFS path
        List<City> dfsPath = DFS.dfs(start, goal); //DFS path
        List<City> astarPath = ASTAR.astar(start, goal); //A* path

        StringBuilder output = new StringBuilder();

        output.append("\n");

        output.append("Breadth-First Search Results: \n");

        for (City city : bfsPath) {

            output.append(city.getCity()).append("\n");

        }

        int bfsSteps = bfsPath.size() - 1;

        output.append("That took " + bfsSteps + " hops to find.\n");

        double bfsTotal = 0;

        for (int i = 0; i < bfsSteps; i++) {

            City a = bfsPath.get(i);
            City b = bfsPath.get(i + 1);

            bfsTotal += City.getDist(a, b);

        }

        output.append("Total distance = " + Math.round(bfsTotal) + " miles.\n");


        output.append("\n");
        output.append("\n");

        output.append("Depth-First Search Results: \n");

        for (City city : dfsPath) {

            output.append(city.getCity()).append("\n");

        }

        int dfsSteps = dfsPath.size() - 1;

        output.append("That took " + dfsSteps + " hops to find.\n");

        double dfsTotal = 0;

        for (int i = 0; i < dfsSteps; i++) {

            City a = dfsPath.get(i);
            City b = dfsPath.get(i + 1);

            dfsTotal += City.getDist(a, b);

        }

        output.append("Total distance = " + Math.round(dfsTotal) + " miles.\n");

        output.append("\n");
        output.append("\n");

        output.append("A* Search Results: \n");

        for (City city : astarPath) {

            output.append(city.getCity()).append("\n");

        }

        int astarSteps = astarPath.size() - 1;

        output.append("That took " + astarSteps + " hops to find.\n");

        double astarTotal = 0;

        for (int i = 0; i < astarSteps; i++) {

            City a = astarPath.get(i);
            City b = astarPath.get(i + 1);

            astarTotal += City.getDist(a, b);

        }

        output.append("Total distance = " + Math.round(astarTotal) + " miles.\n");
        output.append("\n");

        BufferedWriter writer;

        if (args[1].equals("-")) {

            writer = new BufferedWriter(new OutputStreamWriter(System.out));

        } else {

            writer = new BufferedWriter(new FileWriter(args[1]));

        }

        writer.write(output.toString());
        writer.flush();
        writer.close();

    }


    /**
     *
     * Reads city data from city.dat file and builds a cityMap.
     * Reads each line in file that contains city name, state,
     * latitude, and longitude.
     *
     * @param filename name of city file
     * @throws IOException if an error occurs reading file
     */
    public static void setCities(String filename) throws IOException {

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {

            String cityLine = in.readLine();

            while (cityLine != null) { //reads every line of city.dat file

                String fields[] = cityLine.split("\\s+");

                String cityName = fields[0];
                String stateName = fields[1];
                double latNum = Double.parseDouble(fields[2]);
                double longNum = Double.parseDouble(fields[3]);

                City city = new City(cityName, stateName, latNum, longNum); //Calling city constructor

                cityMap.put(cityName, city);

                cityLine = in.readLine(); //move to next line each iteration

            }

        }

    }

    /**
     *
     * Reads edge data from edge.dat file and builds neighbor list
     * for each individual city. Since it's a bidirectional graph
     * in the map, then both of the cities consider each other as
     * neighbors. Each line contains two city names that are
     * neighbors.
     *
     * @param filename name of edge file
     * @throws IOException if an error occurs reading file
     */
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


