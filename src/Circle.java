public class Circle extends Shape {
    private double radius;

    public Circle() {

    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }



    @Override
    double calculateArea() {
        return 3.14 * (getRadius() * getRadius());
    }

    @Override
    double calculateCircumference() {
        return 2 * 3.14 * getRadius();
    }
    @Override
    public String toString() {
        return "Circle Area for radius: " + getRadius() +
                " is: " + String.format("%.2f", calculateArea()) +
                ".\nCircle Circumference for radius: " + getRadius() +
                " is: " + String.format("%.2f",calculateCircumference());
    }
}
