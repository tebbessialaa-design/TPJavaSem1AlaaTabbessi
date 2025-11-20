import java.util.Scanner;
public class temperature {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        float t;
        System.out.println("donner la température");
        t=Sc.nextFloat();
        if (t<0){
            System.out.println("Glace");
        }
        else if (t<100 ){
            System.out.println("Eau");
        }
        else {
             System.out.println("vapeur");
             }
        Sc.close();
    }}
