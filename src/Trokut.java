public class Trokut extends Oblik {
    private final double a;
    private final double b;
    private final double c;

    public Trokut(String naziv, double a, double b, double c) {
        super(naziv);
        provjeriDimenziju(a, "Stranica a");
        provjeriDimenziju(b, "Stranica b");
        provjeriDimenziju(c, "Stranica c");
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Stranice " + a + ", " + b + ", " + c + " ne zadovoljavaju nejednakost trokuta.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    @Override
    public double povrsina() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double opseg() {
        return a + b + c;
    }

    @Override
    public String toString() {
        return "Trokut[naziv=" + getNaziv() + ", a=" + a + ", b=" + b + ", c=" + c + "]";
    }
}
