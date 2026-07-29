import java.util.Scanner;

public class devoir {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("=======Bienvenue sur la plateforme étudiant======");
        System.out.println("Veuillez entrer le nom :");
        String nom = sc.nextLine();
        System.out.println("Veuillez entre le(s) prénom(s) : ");
        String prenom = sc.nextLine();
        System.out.println("Calcul des moyennes :");
        System.out.println("=====Matiere JAVA=====");
        System.out.println("Saisir la note :");
        Double notej = sc.nextDouble();
        System.out.println("=====Matiere PYTHON=====");
        System.out.println("Saisir la note :");
        Double notep = sc.nextDouble();
        Double mg = (notej + notep)/2;
        System.out.println("=====Information de l'étudiant=====");
        System.out.println("Nom : "+ nom);
        System.out.println("Prénom(s) : "+prenom);
        System.out.println("Moyenne générale : "+ mg);
        if (mg >= 10 && mg <= 20){
            System.out.println("Excellent vous etes admis");
        }else{
            System.out.println("Echoué(e)");
        }
        System.out.println("====================================");

        sc.close();


    }
}