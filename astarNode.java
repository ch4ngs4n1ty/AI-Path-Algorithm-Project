public class astarNode {


    double g; //g(n) of A* algorithm
    double h; //h(n) of A* algorithm
    double f; //(f(n) of A* algorithm

    City city;
    City parent;

    public astarNode(City city, City parent, double g, double h) {

        this.city = city;
        this.parent = parent;
        this.g = g;
        this.h = h;
        this.f = g + h;

    }

    public City get_astarCity() {

        return this.city;

    }

    /*
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof City)) return false;

    }
    */

}
