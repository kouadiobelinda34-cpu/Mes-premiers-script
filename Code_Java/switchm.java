import java.util.Scanner;
public class switchm{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Veuillez saisir la moyenne : ");
        double mg = sc.nextDouble();
        switch (mg){
            case mg > 10:
                System.out.println("Admis(e)");
                break;
            case mg < 10:
                System.out.println("Echoué(e)");
                break;
            case mg < 0 && mg > 20:
                System.out.println("Erreur. Note comprise entre 0 et 20");
                break;
            default:
                System.out.println("Invalide");
                break;
        }
    }
}
