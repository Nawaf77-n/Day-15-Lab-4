public class Triangle extends Shape {
    private double height;
    private double base;

    public Triangle () {

    }

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    @Override
    double calculateArea() {
        return (getBase() * getHeight()) / 2;
    }

    @Override
    double calculateCircumference() {
        return 3 * getHeight();
    }

    @Override
    public String toString() {
        return "Triangle Area for height: " + getHeight() +
                ", and Base: " + getBase() +
                " is: " + String.format("%.2f",calculateArea()) +
                ".\nEquilateral Triangle Perimeter for height: " + getHeight() +
                ", and Base: " + getBase() +
                " is: " + String.format("%.2f",calculateCircumference());
    }
}
