/**
 * Student implementation of A* nodes.
 * This class represents each individual A* node
 * tracking its g(n), h(n), and f(n) value for
 * path finding algorithms.
 *
 * @author Ethan Chang
 */
public class astarNode {

    /** g(n) of A* algorithm */
    double g;
    /** h(n) of A* algorithm */
    double h;
    /** (f(n) of A* algorithm */
    double f;

    /** City representation of A* node */
    City city;
    /** Parent city representation of A* node */
    City parent;

    /**
     * A* Node constructor representing each A* node.
     *
     * @param city name of city
     * @param parent name of parent city
     * @param g cost from start city to selected city
     * @param h heuristic cost or straight line distance value
     */
    public astarNode(City city, City parent, double g, double h) {

        this.city = city;
        this.parent = parent;
        this.g = g;
        this.h = h;
        this.f = g + h;

    }

    /**
     * Return City object from A* class
     *
     * @return city representation of A* node
     */
    public City get_astarCity() {

        return this.city;

    }

    /**
     * Return total cost of A* node
     *
     * @return f value for A* node
     */
    public double getFVal() {

        return this.f;

    }

}
