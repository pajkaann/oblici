public class Main {
    public static void main(String[] args) {
        Oblik[] oblici = {
            new Krug("kotač", 0.35),
            new Pravokutnik("stol", 1.6, 0.8),
            new Kvadrat("pločica", 0.3),
            new Trokut("jedro", 3, 4, 5),
            new Krug("sat", 0.15),
            new Pravokutnik("vrata", 0.9, 2.1)
        };

        System.out.println("Svi oblici:");
        for (Oblik o : oblici) {
            System.out.printf("%s | površina = %.2f | opseg = %.2f%n", o, o.povrsina(), o.opseg());
        }

        double ukupnaPovrsina = 0;
        for (Oblik o : oblici) {
            ukupnaPovrsina += o.povrsina();
        }
        System.out.printf("%nUkupna površina: %.2f%n", ukupnaPovrsina);

        Oblik najveciOpseg = oblici[0];
        for (Oblik o : oblici) {
            if (o.opseg() > najveciOpseg.opseg()) {
                najveciOpseg = o;
            }
        }
        System.out.printf("Oblik s najvećim opsegom: %s (opseg = %.2f)%n", najveciOpseg, najveciOpseg.opseg());

        System.out.println("\nPosebni podaci:");
        for (Oblik o : oblici) {
            if (o instanceof Krug k) {
                System.out.printf("%s ima promjer %.2f%n", k.getNaziv(), k.promjer());
            } else if (o instanceof Pravokutnik p && !(p instanceof Kvadrat)) {
                System.out.println(p.getNaziv() + (p.jeLezeci() ? " je ležeći" : " nije ležeći"));
            }
        }

        System.out.println("\nProvjera neispravnih vrijednosti:");
        try {
            new Trokut("nemoguć", 1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Greška: " + e.getMessage());
        }
        try {
            new Krug("", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Greška: " + e.getMessage());
        }

        System.out.println("\nJednakost krugova: " + new Krug("a", 2).equals(new Krug("b", 2)));
    }
}
