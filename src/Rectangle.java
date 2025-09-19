public class Rectangle implements Shape {
    int width;
    int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width*height;
    }

    public double perimeter() {
        return 2*(width+height);
    }

    public String getName() {
        return "Rectangle";
    }
}
