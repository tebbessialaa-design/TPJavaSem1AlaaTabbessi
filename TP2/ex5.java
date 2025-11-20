import java.util.Scanner;
public class ex5 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int m,a ,j=0;
         System.out.println("donner un mois entre 1 et 12:");
        m=sc.nextInt();
        while(m<1||m>12){
            System.out.println("donner un mois entre 1 et 12:");
        m=sc.nextInt();
        }
        System.out.println("entrez une annee:");
        a=sc.nextInt();
        switch(m){
            case 1: case 3: case 5: case 7: case 8: case 12: case 10:
            j=31;
            break;
            case 4,6,9,11:
            j=30;
            break;
            case 2:
            if ((a%4==0)&&(a%100!=0)||(a%400==0)){
                j=29;
            }
            else{
                j=28;
            }
            break;
        }
        System.out.println("en "+a+" le mois numero "+m+" a "+j);




    }
}