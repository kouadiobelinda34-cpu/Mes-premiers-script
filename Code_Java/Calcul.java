import java.util.Scanner;
public class Calcul{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("====Information de l'etudiant(e)====");
        System.out.print("Veuillez entrer le nom de l'étudiant(e) : ");
        String nom = sc.nextLine();
        System.out.print("Veuillez entrer le(s) prénom(s) de l'étudiant(e) : ");
        String pren = sc.nextLine();
        System.out.println("===================================");
        System.out.println("====Enregistrement des notes====");
        System.out.println("------Java------");
        System.out.println("Veuillez saisir la note : ");
        double notej = sc.nextDouble();
        if (notej >= 0 && notej <= 20){
            System.out.println("Enregistrée");

        }else{
            System.out.println("Erreur");
        }
        System.out.println("----------------");
        System.out.println("-----Python------");
        System.out.println("Veuillez saisir la note : ");
        double notep = sc.nextDouble();
        if (notep >= 0 && notep <= 20){
            System.out.println("Enregistrée");

        }else{
            System.out.println("Erreur");
        }
        System.out.println("------------------");
        System.out.println("------Déontologie------");
        System.out.println("Veuillez saisir la note : ");
        double noted = sc.nextDouble();
        if (noted >= 0 && noted <= 20){
            System.out.println("Enregistrée");

        }else{
            System.out.println("Erreur");
        }
        System.out.println("-----------------");
        double mg = (noted + notep + notej)/3;
        System.out.println("=======Bulletin de l'étudiant(e)========");
        System.out.println("Nom : "+nom);
        System.out.println("Prénom(s) : "+ pren);
        System.out.println("Note de java : "+notej);
        System.out.println("Note de Python : "+notep);
        System.out.println("Note de déontologie : "+noted);
        System.out.println("Moyenne générale : "+ mg);
        if(mg >= 10){
            System.out.println("Admis(e)");
        }else{
            System.out.println("Echoué(e)");
        }
        System.out.println("===========================================");

        sc.close();


            

    
    }
}