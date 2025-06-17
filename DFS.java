import java.util.*;

/**
 * Implementation of Depth-First Search to build paths
 * from graph of cities
 *
 * It was given with a start and finish city, finding
 * the path using DFS algorithm and return list of cities
 * from start to finish.
 *
 * @author Ethan Chang
 */
public class DFS {

    /**
     * Gets the path between two cities by utilizing
     * Depth-First Search. It begins from start city and
     * checks neighbor list in descending alphabetical order.
     * Finally, it returns a path.
     *
     * @param start  start city of graph map
     * @param finish goal city of graph map
     * @return list of City representing path from start to finish or empty list if no path found
     */
    public static List<City> dfs(City start, City finish) {

        Stack<City> stackCity = new Stack<>();
        Set<City> visitedCity = new HashSet<>();

        Map<City, City> predecessor = new HashMap<>();

        stackCity.push(start);
        visitedCity.add(start);
        predecessor.put(start, start);

        while (!stackCity.isEmpty()) {

            City current = stackCity.pop();

            if (current.equals(finish)) {

                break;
            }

            List<City> neighbors = current.getNeighbors();

            // Sort neighbors in descending alphabetical order with city's name.
            // Keeps DFS path consistent and simple to match results.
            Collections.sort(neighbors, new Comparator<City>() {
                @Override
                public int compare(final City a, final City b) {

                    return b.getCity().compareTo(a.getCity());

                }

            });

            for (City neighbor : neighbors) {

                if (!visitedCity.contains(neighbor)) {

                    stackCity.push(neighbor);
                    visitedCity.add(neighbor);
                    predecessor.put(neighbor, current);

                }

            }

        }

        List<City> cityPath = new LinkedList<>();

        if (predecessor.containsKey(finish)) {

            City cityCurrent = finish;

            while (cityCurrent != start) {

                cityPath.add(0, cityCurrent);
                cityCurrent = predecessor.get(cityCurrent);

            }

            cityPath.add(0, start);

        } else {

            return new ArrayList<>();

        }

        return cityPath;

    }

}
