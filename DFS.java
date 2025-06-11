import java.util.*;

/**
 * Depth-First Search class to find paths for cities.
 *
 *
 */
public class DFS {

    /**
     * Finds a path between two cities using Depth-First Search (DFS).
     *
     * Starts at the given start city and explores as far as possible along each branch before backtracking.
     * Neighbors are visited in reverse alphabetical order.
     *
     * @param start  the starting City
     * @param finish the goal City
     * @return a list of City objects representing the path from start to finish or an empty list if no path is found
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

            Collections.sort(neighbors, new Comparator<City>() { //Purpose of this is to sort neighbor's list in descending alphabetical order
                public int compare(final City a, final City b) { //helper function allowing to sort neighbors descending alphabetical order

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
