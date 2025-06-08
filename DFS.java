import java.util.*;

/**
 *
 */
public class DFS {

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

            Collections.sort(neighbors, new Comparator<City>() {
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
