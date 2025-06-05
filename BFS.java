import java.util.*;

public class BFS {

    public static List<City> bfs(City start, City finish) {

        //Set<City> visitedCity = new HashSet<>();
        Queue<City> queueCity = new LinkedList<>();
        Map<City, City> predecessors = new HashMap<>();

        queueCity.add(start);
        //visitedCity.add(start);
        predecessors.put(start, start);

        while (!queueCity.isEmpty()) {

            City current = queueCity.remove();

            if (current.equals(finish)) {

                break;

            }

            List<City> neighbors = current.getNeighbors();

            if (neighbors != null) {

                for (City neighbor : neighbors) {

                    if (!predecessors.containsKey(neighbor)) {

                        predecessors.put(neighbor, current);
                        queueCity.add(neighbor);

                        //visitedCity.add(neighbor);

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
