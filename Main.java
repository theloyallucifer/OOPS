import Shape.Figure;

public class Main {
    public static void main(String[] args) {
        Figure fig = new Figure();

        double cubeVol = fig.volume(3);
        System.out.println("Cube Volume: " + cubeVol);

        double cylinderVol = fig.volume(2, 5);
        System.out.println("Cylinder Volume: " + cylinderVol);

        double boxVol = fig.volume(4, 3, 2);
        System.out.println("Rectangular Box Volume: " + boxVol);
    }
}
