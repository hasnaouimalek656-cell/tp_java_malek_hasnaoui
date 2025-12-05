import java.util.Scanner;
public class rech_deco {
    public static void main(String[] args) {
        int x,sup, inf,n, mil;
        Scanner Sc=new Scanner(System.in);  
        int[] tab={1,2,3,4,5,6,7,8,9};
        System.out.println("Donner x");
        x=Sc.nextInt();
        inf=0;
        sup=tab.length;
        do{
            mil=(inf+sup)/2;
            if (x< tab[mil]) {
                sup=mil-1;
                
            }else{
                inf=mil+1;

            }

        }
        while((x==tab[mil]) || (inf>sup ));
}
}