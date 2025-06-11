import java.util.*;
import java.io.*;

public class ASTAR {

    public static List<City> astar(City start, City finish) {

        //distance equation: sqrt( (lat1 - la2) * (lat1 - lat2) + (lon1 - lon2) * (lon1 - lon2) ) * 100

        Map<City, Double> gCityVal = new HashMap<>();

        Map<City, City> predecessors = new HashMap<>();

        PriorityQueue<astarNode> pqueueCity = new PriorityQueue<astarNode>(Comparator.comparingDouble(n -> n.f));

        Set<City> vistedCity = new HashSet<>();

        gCityVal.put(start, 0.0);
        predecessors.put(start, start);
        double h = City.getDist(start, finish);

        pqueueCity.add(new astarNode(start, null, gCityVal.get(start), h));

        while (!pqueueCity.isEmpty()) {

            astarNode current = pqueueCity.poll();

            City currentCity = current.get_astarCity();

            if (current.get_astarCity().equals(finish)) {

                break;

            }

            List<City> neighbors = current.get_astarCity().getNeighbors();

            for (City neighbor : neighbors) {

                double update_gCityyVal = gCityVal.get(currentCity) + City.getDist(currentCity, neighbor);

                if (!gCityVal.containsKey(neighbor) || update_gCityyVal < gCityVal.get(neighbor)) {

                    gCityVal.put(neighbor, update_gCityyVal);
                    vistedCity.add(currentCity);
                    predecessors.put(neighbor, currentCity);
                    double update_hCityVal = City.getDist(neighbor, finish);

                    pqueueCity.add(new astarNode(neighbor, currentCity, update_gCityyVal, update_hCityVal));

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
