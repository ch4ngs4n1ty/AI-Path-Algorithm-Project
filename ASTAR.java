import java.util.*;

/**
 * Implementation of A* Search to build paths
 * from graph of cities.
 *
 * It was given with a start and finish city, finding the
 * path using A* algorithm and return list of
 * cities from start to finish.
 *
 * @author Ethan Chang
 */
public class ASTAR {

    /**
     * Gets the shortest path between two cities by utilizing
     * A* Search. It begins from start city and
     * checks neighbor list. Algorithm expands lowest
     * f(n) node by adding up h(n) and g(n).
     * Finally, it returns shortest path.
     *
     * @param start start city of graph map
     * @param finish goal city of graph map
     * @return list of City representing path from start to finish or empty list if no path found
     */
    public static List<City> astar(City start, City finish) {

        //distance equation: sqrt( (lat1 - la2) * (lat1 - lat2) + (lon1 - lon2) * (lon1 - lon2) ) * 100

        // Double will be the stored as g(n) value of city
        Map<City, Double> gCityVal = new HashMap<>();

        Map<City, City> predecessors = new HashMap<>();

        // Sorts the priority queue of A* object nodes
        // Using priority queue data structure to always get lowest f(n) when using poll function
        // Purpose is to sort total estimated cost which is f(n)
        // Compares two A* nodes and lower f(n) will be first to check
        PriorityQueue<astarNode> pqueueCity = new PriorityQueue<>(new Comparator<astarNode>() {
            @Override
            public int compare(astarNode astar1, astarNode astar2) {

                return Double.compare(astar1.getFVal(), astar2.getFVal());

            }

        });

        gCityVal.put(start, 0.0);
        predecessors.put(start, start);
        double h = City.getDist(start, finish);

        pqueueCity.add(new astarNode(start, null, 0.0, h)); // Starting astarNode added into priority queue

        while (!pqueueCity.isEmpty()) {

            astarNode current = pqueueCity.poll();

            City currentCity = current.get_astarCity();

            if (current.get_astarCity().equals(finish)) {

                break;

            }

            List<City> neighbors = current.get_astarCity().getNeighbors();

            if (neighbors != null) {

                for (City neighbor : neighbors) {

                    // Calculating g value for this specific neighbor
                    double update_gCityVal = gCityVal.get(currentCity) + City.getDist(currentCity, neighbor);

                    // If this neighbor hasn't been checked yet or if the updated g(n) is less than neighbor's original g value
                    if (!gCityVal.containsKey(neighbor) || update_gCityVal < gCityVal.get(neighbor)) {

                        gCityVal.put(neighbor, update_gCityVal); //adds unchecked neighbor into map with updated g(n) value

                        predecessors.put(neighbor, currentCity);
                        double update_hCityVal = City.getDist(neighbor, finish);
                        pqueueCity.add(new astarNode(neighbor, currentCity, update_gCityVal, update_hCityVal));

                    }
                }
            }
        }

        List<City> cityPath = new LinkedList<>();

        if (predecessors.containsKey(finish)) {

            City cityCurrent = finish;

            while (cityCurrent != start) {

                cityPath.add(0, cityCurrent);
                cityCurrent = predecessors.get(cityCurrent);

            }

            cityPath.add(0, start);

        } else {

            return new ArrayList<>();

        }

        return cityPath;

    }
}
