import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m, a, j;

        do {
            System.out.print("Quel mois : ");
            m = sc.nextInt();
        } while (m < 1 || m > 12);

        System.out.println("Le mois choisi est : " + m);


    }
}