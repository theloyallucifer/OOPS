package Shape;

public class Figure {
    public double volume(double side) {
        return side * side * side;
    }

    public double volume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    public double volume(double length, double width, double height) {
        return length * width * height;
    }
}
