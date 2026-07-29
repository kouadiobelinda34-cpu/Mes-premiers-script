import java.util.Scanner;
public class demoj {
    public static void main(String[]args)
{
    Scanner sc = new Scanner(System.in);
     String nom ="";
     boolean continuer = true;

     while (continuer){
        System.out.println("\nMenu:");
        System.out.println("1. Créer une variable");
        System.out.println("2. Modifier la variable");
        System.out.println("3. Afficher la variable");
        System.out.println("4. Quitter");
        System.out.println("Entrez votre choix :");
        String choix = sc.nextLine();
        switch (choix){
            case "1":
                System.out.print("Entrez le nom");
                nom =sc.nextLine();
                break;

             case "2":
                 System.out.print("Entrez le nouveau nom");
                    nom = sc.nextLine();
                    break;
            case "3":
                System.out.println("Nom=" + nom);
                break;
            case "4":
                System.out.println("Au revoir");
                continuer = false;
                break;
            default:
                System.out.println("Choix invalide, essayer encore.");

        }
     }
     sc.close();
}
}