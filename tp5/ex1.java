public class ex1 {
    public static void main(String[] args) {
        int i, n;
        boolean pair;

        for (i = 0; i < 10; i++) {
            n = mes_fonctions.lecteurN();
            pair = mes_fonctions.estpair(n);

            if (pair) {
                System.out.println(n + " est pair");
            } else {
                System.out.println(n + " est impair");
            }
        }
    }
}