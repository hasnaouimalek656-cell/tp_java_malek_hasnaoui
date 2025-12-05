import java.util.Scanner;
public class saisibuffer {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("Veuillez saisir une phrase");
        String ch2=Sc.nextLine();
        StringBuffer ch= new StringBuffer(ch2); 
        System.out.println("le contenu du StrinBuffer est:"+ch); 
        Sc.close();    





        
    
       
   }
}

