import java.util.Scanner;
public class exercice_1 {
// Méthode LectureN : lit un entier strictement positif
public static int lectureN() {
Scanner sc = new Scanner(System.in);
int x;
do {
System.out.print("Donner un entier positif : ");
x = sc.nextInt();
} while (x <= 0);
return x;
}
// Méthode EstPair : retourne vrai si n est pair
public static boolean estPair(int n) {
return n % 2 == 0;
}
// Programme principal
public static void main(String[] args) {
Scanner Sc = new Scanner(System.in);
int n;
for (int i = 1; i <= 10; i++) {
n = lectureN();
if (estPair(n)) {
System.out.println("Le nombre " + n + " est pair");
}
}
Sc.close();
}
}