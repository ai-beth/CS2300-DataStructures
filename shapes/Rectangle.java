
public class Rectangle implements Comparable<Rectangle> {
    double width;
    double height;

    //Constructor for Rectangle
    public Rectangle(double w, double h){
        width = w;
        height = h;
    }

    //Method to get the area of rectangle
    public double getArea() { return width * height; }

    //MEthod to get the perimeter of rectangle
    public double getPerimeter() { return  2 * (width + height); }

    //Return true if the rectangles are equal to each other
    @Override
    public boolean equals(Object o) {
        Rectangle rectangle = (Rectangle) o;
        return (width == rectangle.width && height == rectangle.height) ||
                (width == rectangle.height && height == rectangle.width);
    }

    //Compare the rectangles for sorting
    public int compareTo(Rectangle c) {return Double.compare(this.getArea(), c.getArea());
    }

    //toString representation
    @Override
    public String toString() { return "Rectangle(" + width + "," + height + ')';}

}

