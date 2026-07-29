import java.util.Scanner;

public class Bulletin {

    // ==========================
    // COULEURS ANSI
    // ==========================
    public static final String VERT = "\u001B[32m";
    public static final String ROUGE = "\u001B[31m";
    public static final String RESET = "\u001B[0m";

    // ==========================
    // COEFFICIENTS
    // ==========================
    public static final int COEF_CSHARP = 2;
    public static final int COEF_JAVA   = 2;
    public static final int COEF_PYTHON = 2;
    public static final int COEF_ALGO   = 4;

    // ==========================
    // FONCTION MENTION
    // ==========================
    public static String calculMention(double moyenne) {

        if (moyenne >= 16)
            return "Très Bien";
        else if (moyenne >= 14)
            return "Bien";
        else if (moyenne >= 12)
            return "Assez Bien";
        else if (moyenne >= 10)
            return "Passable";
        else
            return "Insuffisant";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix = 0;

        while (choix != 3) {

            try {

                System.out.println();
                System.out.println("╔════════════════════════════════════╗");
                System.out.println("║          MENU GENERAL              ║");
                System.out.println("╠════════════════════════════════════╣");
                System.out.println("║ 1 - Saisir Bulletin                ║");
                System.out.println("║ 2 - Membres du Groupe              ║");
                System.out.println("║ 3 - Quitter                        ║");
                System.out.println("╚════════════════════════════════════╝");

                System.out.print("Votre choix : ");
                String tempChoix = sc.nextLine().trim();

                if (tempChoix.equals("")) {
                    System.out.println("Le choix est obligatoire !");
                    continue;
                }

                choix = Integer.parseInt(tempChoix);

                switch (choix) {

                    case 1:

                        String continuer = "OUI";

                        while (continuer.equalsIgnoreCase("OUI")) {

                            // ==========================
                            // ANNEE ACADEMIQUE
                            // ==========================
                            String annee;
                            while (true) {
                                System.out.print("Entrez l'année académique (ex : 2025-2026) : ");
                                annee = sc.nextLine().trim();

                                if (annee.equals("")) {
                                    System.out.println("L'année académique est obligatoire !");
                                    continue;
                                }

                                if (!annee.contains("-")) {
                                    System.out.println("Format invalide !");
                                    continue;
                                }

                                String[] parties = annee.split("-");
                                if (parties.length != 2) {
                                    System.out.println("Format invalide !");
                                    continue;
                                }

                                try {
                                    int debut = Integer.parseInt(parties[0]);
                                    int fin = Integer.parseInt(parties[1]);

                                    if (fin != debut + 1) {
                                        System.out.println("L'année doit être consécutive !");
                                        continue;
                                    }
                                    break;

                                } catch (Exception e) {
                                    System.out.println("Veuillez entrer une année valide !");
                                }
                            }

                            // ==========================
                            // NOM
                            // ==========================
                            String nom;
                            while (true) {
                                System.out.print("Entrez le nom de l'étudiant : ");
                                nom = sc.nextLine().trim();

                                if (nom.equals("")) {
                                    System.out.println("Le nom est obligatoire !");
                                    continue;
                                }

                                if (!nom.matches("[a-zA-ZÀ-ÖØ-öø-ÿ _-]+")) {
                                    System.out.println("Le nom ne doit pas contenir de caractères spéciaux !");
                                } else break;
                            }

                            // ==========================
                            // SEXE
                            // ==========================
                            String sexe;
                            while (true) {
                                System.out.print("Entrez le sexe (M/F) : ");
                                sexe = sc.nextLine().trim().toUpperCase();

                                if (sexe.equals("")) {
                                    System.out.println("Le sexe est obligatoire !");
                                } else if (!(sexe.equals("M") || sexe.equals("F"))) {
                                    System.out.println("Veuillez entrer M ou F !");
                                } else break;
                            }

                            // ==========================
                            // DATE DE NAISSANCE
                            // ==========================
                            String dateNaissance;
                            while (true) {
                                System.out.print("Entrez la date de naissance (JJ/MM/AAAA) : ");
                                dateNaissance = sc.nextLine().trim();

                                if (!dateNaissance.matches("\\d{2}/\\d{2}/\\d{4}")) {
                                    System.out.println("Format invalide !");
                                } else break;
                            }

                            // ==========================
                            // SAISIE NOTES
                            // ==========================
                            double noteCsharp = saisirNote(sc, "C#");
                            double noteJava   = saisirNote(sc, "Java");
                            double notePython = saisirNote(sc, "Python");
                            double noteAlgo   = saisirNote(sc, "Algorithmique");

                            // ==========================
                            // CALCUL MOYENNE PONDEREE
                            // ==========================
                            int totalCoef = COEF_CSHARP + COEF_JAVA + COEF_PYTHON + COEF_ALGO;

                            double totalPoints =
                                    noteCsharp * COEF_CSHARP +
                                    noteJava   * COEF_JAVA +
                                    notePython * COEF_PYTHON +
                                    noteAlgo   * COEF_ALGO;

                            double moyenne = totalPoints / totalCoef;

                            String mention = calculMention(moyenne);

                            // ==========================
                            // AFFICHAGE TABLEAU ASCII
                            // ==========================
                            System.out.println();
                            System.out.println("╔══════════════════════════════════════════════════╗");
                            System.out.println("║                BULLETIN DE NOTES                 ║");
                            System.out.println("╠══════════════════════════════════════════════════╣");
                            System.out.printf ("║ Étudiant : %-40s ║\n", nom);
                            System.out.printf ("║ Année Académique : %-30s      ║\n", annee);
                            System.out.printf ("║ Date de Naissance : %-29s     ║\n", dateNaissance);
                            System.out.println("╚══════════════════════════════════════════════════╝");

                            System.out.println();
                            System.out.println("╔══════════════════════════════════════════════════╗");
                            System.out.println("║ Matière           │ Note │ Coef │ Total          ║");
                            System.out.println("╠══════════════════════════════════════════════════╣");

                            System.out.printf("║ %-18s │ %-4.2f │ %-4d │ %-14.2f ║\n",
                                    "C#", noteCsharp, COEF_CSHARP, noteCsharp * COEF_CSHARP);

                            System.out.printf("║ %-18s │ %-4.2f │ %-4d │ %-14.2f ║\n",
                                    "Java", noteJava, COEF_JAVA, noteJava * COEF_JAVA);

                            System.out.printf("║ %-18s │ %-4.2f │ %-4d │ %-14.2f ║\n",
                                    "Python", notePython, COEF_PYTHON, notePython * COEF_PYTHON);

                            System.out.printf("║ %-18s │ %-4.2f │ %-4d │ %-14.2f ║\n",
                                    "Algorithmique", noteAlgo, COEF_ALGO, noteAlgo * COEF_ALGO);

                            System.out.println("╠══════════════════════════════════════════════════╣");

                            System.out.printf("║ TOTAL COEFFICIENTS : %-27d ║\n", totalCoef);
                            System.out.printf("║ MOYENNE PONDÉRÉE   : %-27.2f ║\n", moyenne);
                            System.out.printf("║ MENTION            : %-27s ║\n", mention);

                            System.out.println("╠══════════════════════════════════════════════════╣");

                            if (moyenne >= 10) {
                                System.out.printf("║ RÉSULTAT : %sADMIS%s%-34s║\n", VERT, RESET, "");
                            } else {
                                System.out.printf("║ RÉSULTAT : %sÉCHOUÉ%s%-33s║\n", ROUGE, RESET, "");
                            }

                            System.out.println("╚══════════════════════════════════════════════════╝");
                            System.out.println();

                            // Continuer ?
                            System.out.print("Voulez-vous saisir un autre bulletin ? (OUI/NON) : ");
                            continuer = sc.nextLine().trim().toUpperCase();
                        }

                        break;

                    case 2:
                        System.out.println("Membres du groupe :");
                        System.out.println("- Étudiant 1");
                        System.out.println("- Étudiant 2");
                        System.out.println("- Étudiant 3");
                        System.out.println();
                        break;

                    case 3:
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide !");
                }

            } catch (Exception e) {
                System.out.println("Erreur de saisie !");
            }
        }

        sc.close();
    }

    // ==========================
    // FONCTION SAISIE NOTE
    // ==========================
    public static double saisirNote(Scanner sc, String matiere) {
        while (true) {
            try {
                System.out.print("Entrez la note de " + matiere + " : ");
                String valeur = sc.nextLine().trim();

                double note = Double.parseDouble(valeur);

                if (note < 0 || note > 20) {
                    System.out.println("La note doit être entre 0 et 20 !");
                    continue;
                }

                return note;

            } catch (Exception e) {
                System.out.println("Veuillez entrer une note valide !");
            }
        }
    }
}