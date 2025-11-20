import java.util.Scanner;
public class EntierPaire{
    public static int lectureN(Scanner sc) {
        int n;
        do{
            System.out.println("donner un entier strictement positif :");
            n=Sc.nextInt();
        }while(n<0);
        return n;
}public static boolean estPair(int n){
    return n%2==0;
}
public static void main(String[]args){
    Scanner Sc=new Scanner(System.in);
    int[]nombre = new int [10];
    for (int i =0 ; i<10;i++){
        nombre[i]=lectureN(sc);
    }
    System.out.println("les entirs paire sont:");
    for (int i =0 ; i<0 ; i++){
        if (estPair(nombre[i])){
            System.out.println(nombre[i]);
        }
    }
}
}