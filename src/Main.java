import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        while (true){
            System.out.println("Choose a Shape(Circle or Rectangle):");
            String choice= scanner.next();
            switch (choice){
                case "Circle":
                    System.out.println("Enter the Radius of Circle:");
                    int radius=scanner.nextInt();
                    Circle circle=new Circle(radius);
                    System.out.println("Shape: "+circle.getName());
                    System.out.println("Area: "+circle.area());
                    System.out.println("Perimeter: "+circle.perimeter());
                    break;
                case "Rectangle":
                    System.out.println("Enter the Width of the Rectangle: ");
                    int width=scanner.nextInt();
                    System.out.println("Enter the height of the Rectangle: ");
                    int height=scanner.nextInt();
                    Rectangle rectangle=new Rectangle(width,height);
                    System.out.println("Area: "+rectangle.area());
                    System.out.println("Perimeter: "+rectangle.perimeter());
                    break;
                case "Exit":
                    System.out.println("Exiting program...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid Operation");

            }
        }

    }
}