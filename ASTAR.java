import java.util.*;
import java.io.*;

public class ASTAR {

    public static List<City> astar(City start, City finish) {

        //distance equation: sqrt( (lat1 - la2) * (lat1 - lat2) + (lon1 - lon2) * (lon1 - lon2) ) * 100

        Map<City,  Double> gCityVal = new HashMap<>();

        Map<City, City> predecessor = new HashMap<>();

        PriorityQueue<astarNode> pqueueCity = new PriorityQueue<astarNode>(Comparator.comparingDouble(n -> n.f));

        Set<City> vistedCity = new HashSet<>();

        gCityVal.put(start, 0.0);
        predecessor.put(start, start);
        double h = City.getDist(start, finish);

        pqueueCity.add(new astarNode(start, null, gCityVal.get(start), h));

        while (!pqueueCity.isEmpty()) {

            astarNode current = pqueueCity.poll();

            if (current.get_astarCity().equals(finish)) {

                break;

            }

            List<City> neighbors = current.get_astarCity().getNeighbors();

            for (City neighbor : neighbors) {

                City currentCity = current.get_astarCity();

                double update_gCityyVal = gCityVal.get(current) + City.getDist(currentCity, neighbor);
                vistedCity.add(current.get_astarCity());
                predecessor.put(neighbor, currentCity);


            }



        }



        return new ArrayList<>();

    }

}
