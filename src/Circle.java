public class Circle implements Shape{

    int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public double area()
    {
        return Math.PI*radius*radius;
    }
    public double perimeter() {

        return 2*Math.PI*radius;
    }
    public String getName() {
        return "Circle";
    }
}
