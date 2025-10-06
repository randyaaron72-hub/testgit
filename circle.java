import java.util.Scanner;

public class circle {
    public static void main(String[] args) {
        double rayon, perimetre ;
        Scanner lectureclavier = new Scanner (System.in);
        System.out.println("entrer la valeur du rayon");
        rayon = lectureclavier.nextDouble();
        perimetre=2 * Math.PI * rayon;
        System.out.println("le perimetre du cercle est de "+perimetre);
    }
}