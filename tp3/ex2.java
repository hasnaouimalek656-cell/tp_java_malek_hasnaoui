import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        String ch ;
        char a;
        int x ,i;
        
        
        a=Sc.next().CharAt();
        ch=Sc.nextLine();
        while (ch.length()>20) {
            System.out.println(ch); 
        }
        
        for ( i = 0; i < ch.length(); i++) {
            if (ch.charAt(i)==a) {
               x=x+1 ;
            }

        }
        System.out.println(x);

    }}