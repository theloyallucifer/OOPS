public class MachinePart implements Volume {
    private double s1, s2, s3;

    public MachinePart(double s1, double s2, double s3) {
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    public double involume() {
        return 0.5 * Math.PI * s1 * s2 * s3;
    }

    public double outvolume() {
        return (4.0 / 3.0) * Math.PI * s1 * s2 * s3;
    }
}
