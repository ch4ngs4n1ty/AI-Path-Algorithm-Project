import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
 *
 *
 */
public class Search {

    private Map<String, Node> graph;

    public static void main(String[] args) throws IOException {

            setCity("city.dat");

    }

    public static void setCity(String filename) throws IOException {

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {

            String line = in.readLine();

        }

    }
    //static Map<String, City> map = new HashMap<>();

}
