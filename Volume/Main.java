public class Main {
    public static void main(String[] args) {
        MachinePart part = new MachinePart(2, 3, 4);

        System.out.println("Involume: " + part.involume());
        System.out.println("Outvolume: " + part.outvolume());
    }
}
