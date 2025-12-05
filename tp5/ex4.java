public class ex4 {
    public static boolean estarmstrung(int n){
        int s=0,t=n;
        while (t>0) {
            int c=n%10;
            s+=Math.pow(c, 3);
            t/=10;
        }
        return s==n
    }
    public static void main(String[] args) {
        int n;
        n=mes_methode.lecteurN();
        System.out.println("les nombre d'armstrong inférieurs a 1000 sont:");
        for (int i = 0; i < 1000; i++) {
            if (estarmstrung(i)) {
                System.out.println(i);
            }
        }
    }
}
