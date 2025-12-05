package tp6;
import java.util.Scanner;
public class DebugExercice {
    public static  void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("entre un nombre entier:");
        int n=Sc.nextInt();
        int somme=0;
        for (int i = 0; i <= n; i++) {
            somme=somme+i;
        }
        System.out.println("la somme des entiers de 1 a"+n+"est :"+somme);
        Sc.close();
    }
}
    