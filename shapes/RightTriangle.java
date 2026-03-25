
public class RightTriangle implements Comparable<RightTriangle> {
    double base;
    double height;

    //Constructor
    public RightTriangle(double b, double h){
        base = b;
        height = h;
    }

    //Method to get the area of the RT
    public double getArea() { return 0.5 * base * height; }

    //Method to get the perimeter of the RT
    public double getPerimeter() { return  base + height + Math.sqrt(base * base + height * height); }


    //Return true if the triangles are equal to each other
    @Override
    public boolean equals(Object o) {
        RightTriangle rTriangle = (RightTriangle) o;
        return (base == rTriangle.base && height == rTriangle.height) ||
                (base == rTriangle.height && height == rTriangle.base);
    }

    //Compare the triangles for sorting
    public int compareTo(RightTriangle c) {return Double.compare(this.getPerimeter(), c.getPerimeter());
    }

    //toString representation
    @Override
    public String toString() { return "RT(" + base + "," + height + ')';}

}

