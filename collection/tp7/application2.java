import java.util.Scanner;
public class application2 {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        int nl,nc;

        do {
            System.out.println("donner nl");
            nl=Sc.nextInt();
          
            
        } while (nl<30);
        do {
            System.out.println("donner nc");
            nc=Sc.nextInt();  
        } while ( nc<30);
        int [][] m=new int [nl][nc];

        for (int i = 0; i < args.length; i++) {
            for (int j = 0; j < args.length; j++) {
                System.out.println("remplire la matrice M");
                m[i][j]=Sc.nextInt();
            }
            
        }

    }
    
    
    
}
