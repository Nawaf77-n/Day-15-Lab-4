public class Rectangle extends Shape {
    private double height;
    private double width;

    public Rectangle () {

    }

    public Rectangle (double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    double calculateArea() {
        return getWidth() * getHeight();
    }

    @Override
    double calculateCircumference() {
        return 2 * (getHeight() + getWidth());
    }
    @Override
    public String toString() {
        return "Rectangle Area for length: " + getHeight() +
                ", and Width: " + getWidth() +
                " is: " + String.format("%.2f",calculateArea()) +
                ".\nRectangle Perimeter for length: " + getHeight() +
                " is: " + String.format("%.2f",calculateCircumference());
    }
}
