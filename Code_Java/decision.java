import java.util.Scanner ;
public class decision {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Veuillez saisir la moyenne : ");
        double mg = sc.nextDouble();
        if (mg > 10){
            System.out.println("Admis(e)");
        }else if (mg < 10){
            System.out.println("Echoué(e)");
        }else if (mg < 0 && mg > 20){
            System.out.println("La moyenne est comprise 0 et 20");
        }

    }
    

}

