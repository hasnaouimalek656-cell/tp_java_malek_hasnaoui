import java.util.Scanner;

public class ex5 {
    public static double puissance(double x, int n){
        double r=1;
        for (int i = 0; i <=n; i++) {
            r*=x;
        }
        return r;


    }
    public static void main(String[]args){
        Scanner Sc=new Scanner(System.in);
        System.out.println("entrez une valeur entiére");
        double x=Sc.nextDouble();
        System.out.println("entrez une valeur entiére positive N");
        int n=Sc.nextInt();
        System.out.println(x+"^"+n+"="+puissance(x,n));
    }
}
