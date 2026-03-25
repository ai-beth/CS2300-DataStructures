
public class Circle implements Comparable<Circle> {
    double radius;
    public Circle(double r){
        radius = r;
    }
    public double getArea() { return 3.14 * radius * radius; }
    public double getPerimeter() { return 2* 3.14 * radius; }

    @Override
    public boolean equals(Object o) {
        Circle circle = (Circle) o;
        return circle.radius == this.radius;
    }
    public int compareTo(Circle c){
        if(radius == c.radius)
            return 0;
        else if(radius < c.radius)
            return -1;
        else return 1;
    }
    @Override
    public String toString() { return "Circle(" + radius + ')';}

    public static void main(String[] args) {
        Circle c1 = new Circle(3);
        System.out.println(c1);
        System.out.println(c1.getArea()); // 28.26 = 3.14 * 3*3
        System.out.println(c1.getPerimeter()); // 18.84 = 2 * 3.14 * 3
        Circle c2 = new Circle(4);
        System.out.println(c2);
        System.out.println(c2.getArea()); // 50.24 = 3.14 * 4*4
        System.out.println(c2.getPerimeter()); // 25.12 = 2 * 3.14 * 4

        Circle c3 = new Circle(3);
        System.out.println(c1.equals(c3)); // true
        System.out.println(c3.equals(c2)); // false
        System.out.println(c3.equals(c1)); // true

        System.out.println(c1.compareTo(c2)); // a negative integer. -1
        System.out.println(c2.compareTo(c1)); // a positive integer. 1
        System.out.println(c1.compareTo(c3)); // 0
    }
}
