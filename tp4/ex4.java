import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        String ch1;
        while (ch1.length()<=30) {
            System.out.println("donner une chaine");
            ch1=Sc.nextLine();

        }
        String res;
        for (int i = 0; i < ch1.length(); i++) {
           char c=ch1.charAt(i);
           if (c>'a'&& c<'z') {
               c=(char)('a'+(c-'a'+3)%26);
           } else{
            c=(char)('A'+(c-'A'+3)%26);
           }
           res=res+1;
        }
        System.out.println(res);
    }
}
