class Etudiant {
    String nom;
    int age;
    double taille;
    boolean estBoursier;

    static int nombreEtudiants = 0;

    Etudiant(String nom, int age, double taille, boolean estBoursier) {
        this.nom = nom;
        this.age = age;
        this.taille = taille;
        this.estBoursier = estBoursier;
        nombreEtudiants++;
    }

    void afficherInfos() {
        String statut;

        if (estBoursier) {
            statut = "Boursier";
        } else {
            statut = "Non boursier";
        }


        System.out.println("Nom: " + nom);
        System.out.println("Age: " + age);
        System.out.println("Taille: " + taille);
        System.out.println("Statut: " + statut);
    }
}

public class EtudiantApp {
    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Paul", 17, 1.75, true);
        Etudiant e2 = new Etudiant("Marie", 19, 1.65, false);

        e1.afficherInfos();
        e2.afficherInfos();

        System.out.println("Nombre total: " + Etudiant.nombreEtudiants);
    }
}
