import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Circle circle = new Circle(5);
        Circle circle1 = new Circle(8);
        Circle circle2 = new Circle(5.5);
        Circle circle3 = new Circle();

        System.out.println(circle);
        System.out.println(circle1);
        System.out.println(circle2);

        System.out.println("\n------------------------------------------------\n");

        Rectangle rectangle = new Rectangle(5, 3);
        Rectangle rectangle1 = new Rectangle(8, 4);
        Rectangle rectangle2 = new Rectangle(4.3, 10);
        Rectangle rectangle3 = new Rectangle();

        System.out.println(rectangle);
        System.out.println(rectangle1);
        System.out.println(rectangle2);

        System.out.println("\n------------------------------------------------\n");

        Triangle triangle = new Triangle(5, 3);
//        System.out.println(triangle.calculateArea());
//        System.out.println(triangle.calculateCircumference());
        Triangle triangle1 = new Triangle(10, 5);
        Triangle triangle2 = new Triangle(3.5, 4.9);
        Triangle triangle3 = new Triangle();

        System.out.println(triangle);
        System.out.println(triangle1);
        System.out.println(triangle2);



        System.out.println("\nEnter a number of the shape you want to calculate its height and circumference/perimeter: \n1- Circle \n2- Rectangle \n3- Triangle");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter a radius: ");
                double in = input.nextInt();
                circle3.setRadius(in);

                System.out.println("You entered: " + circle3.getRadius() + "\n" + circle3);
                break;
            case 2:
                System.out.println("Enter Rectangle length: ");
                double rHeight = input.nextDouble();
                rectangle3.setHeight(rHeight);

                System.out.println("Enter Rectangle width: ");
                double rWidth = input.nextDouble();
                rectangle3.setWidth(rWidth);

                System.out.println("You entered: " + rectangle3.getHeight() + " and " + rectangle3.getWidth() + "\n" + rectangle3);
                break;

            case 3:
                System.out.println("Enter Triangle height: ");
                double tHeight = input.nextDouble();
                triangle3.setHeight(tHeight);

                System.out.println("Enter Triangle base: ");
                double tBase = input.nextDouble();
                triangle3.setBase(tBase);

                System.out.println("You entered: " + triangle3.getHeight() + " and " + triangle3.getBase() + "\n" + triangle3);
                break;
            default:
                System.out.println("Wrong input");
        }
    }
}