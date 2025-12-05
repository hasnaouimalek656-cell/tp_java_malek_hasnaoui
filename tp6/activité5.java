package tp6;
import java.util.Scanner;
import java.util.StringTokenizer;
public class activité5 {
    public static void name(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("donner une phrase");
        String phrase=Sc.nextLine();
        StringTokenizer st=new StringTokenizer(phrase);
        int nbm=0,nbv=0;
        String lower=phrase.toLowerCase();
        for (int i = 0; i < phrase.length(); i++) {
            char c=lower.charAt(i);
            String x="eauioy";
            if (x.indexOf(c)!=-1) {
                nbv=nbv+1;
            }
            
        }
        String motLong = "";
        st = new StringTokenizer(phrase);
        while (st.hasMoreTokens()) {
            String mot = st.nextToken();
            if (mot.length() > motLong.length()) {
                motLong = mot;
            }
        }

        System.out.println("Nombre de mots : " + nbm);
        System.out.println("Nombre de voyelles : " + nbv);
        System.out.println("Mot le plus long : " + motLong);

        
    }
}



