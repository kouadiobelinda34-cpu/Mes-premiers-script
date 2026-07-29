import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Veuillez saisir la reference du premier produit : ");
        String ref1 = sc.nextLine();
        System.out.println("la reference du premier produit est : " + ref1);

        System.out.print("Veuillez saisir la reference du deuxieme produit : ");
        String ref2 = sc.nextLine();
        System.out.println("La reference du deuxiemeproduit est : " + ref2);

        System.out.print("veuillez saisir la désignation du premier produit : ");
        String des1 = sc.nextLine();
        System.out.println("La désignation du premier produit est : " + des1);

        System.out.print("Veuillez saisir la désignation du deuxieme produit : ");
        String des2 = sc.nextLine();
        System.out.println("La désignation du deuxieme produit est : " + des2);

        System.out.print("Veuillez saisir le prix unitaire du premier produit : ");
        int pu1 = sc.nextInt();

        System.out.print("Veuillez saisir le prix unitaire du deuxieme produit : ");
        int pu2 = sc.nextInt();

        System.out.print("Veuillez saisir la quantité du premier produit : ");
        int qua1 = sc.nextInt();

        System.out.print("Veuillez saisir la quantité du deuxieme produit : ");
        int qua2 = sc.nextInt();

        System.out.println("Ensemble des informations entrées");

        int pt1 = qua1 * pu1;
        System.out.println("Le prix total du premier produit est de : " + pt1);

        int pt2 = qua2 * pu2;
        System.out.println("Le prix total du deuxieme produit est de : " + pt2);

        int mht = pt1 + pt2;
        System.out.println("Le montant hors taxe est de : " + mht);

        double tva1 = (pt1 * 18)/ 100;
        System.out.println("La TVA du premier produit est de " + tva1);

        double tva2 = (pt1 * 18)/ 100;
        System.out.println("La TVA du deuxieme produit est de : " + tva2);

        double cadd1 = (tva1 * 5 )/ 100;
        System.out.println("Le centime additionné du premier produit est de : " + cadd1);

        double cadd2 = (tva2 * 5)/ 100;
        System.out.println("Le centime additionné du deuxieme produit est de : " + cadd2);

        double ttc1 = pt1 + tva1 + cadd1;
        System.out.println("Le montant TTC du premier produit est de : " + ttc1);

        double ttc2 = pt2 + tva2 + cadd2;
        System.out.println("Le montant TTC du deuxieme produit est de : " + ttc2);

        
    sc.close();




    }
}