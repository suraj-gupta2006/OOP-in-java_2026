package Unit4;

abstract class Shape {
    private String id = "shape";
    protected String color = "white";
    public String type = "generic";
    abstract double area();
    public String getId() { return id; }
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) { length=l; width=w; }
    @Override
    double area() { return length*width; }
}

class Circle extends Shape {
    double radius;
    Circle(double r) { radius=r; }
    @Override
    double area() { return Math.PI*radius*radius; }
}

public class AbstractDemo {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5,4);
        Circle cir = new Circle(3);
        System.out.println("Puskar Gurung");
        System.out.println("Rectangle area: " + rect.area() + ", color: " + rect.color);
        System.out.println("Circle area: " + cir.area() + ", type: " + cir.type);
    }
}
