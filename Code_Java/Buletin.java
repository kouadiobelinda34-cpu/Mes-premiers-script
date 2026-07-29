import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.InputMismatchException;

public class Bulletin extends JFrame {

    JTextField txtNom, txtCsharp, txtJava, txtPython, txtAlgo;
    JTextArea zoneResultat;

    public Bulletin() {

        setTitle("Bulletin de Notes");
        setSize(700, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // TITRE
        JLabel titre = new JLabel("BULLETIN DE NOTES", JLabel.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 24));
        titre.setForeground(Color.BLUE);

        add(titre, BorderLayout.NORTH);

        // PANEL PRINCIPAL
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(12, 2, 10, 10));

        // NOM
        panel.add(new JLabel("Nom de l'élève :"));
        txtNom = new JTextField();
        panel.add(txtNom);

        // C#
        panel.add(new JLabel("Note C# :"));
        txtCsharp = new JTextField();
        panel.add(txtCsharp);

        // JAVA
        panel.add(new JLabel("Note Java :"));
        txtJava = new JTextField();
        panel.add(txtJava);

        // PYTHON
        panel.add(new JLabel("Note Python :"));
        txtPython = new JTextField();
        panel.add(txtPython);

        // ALGORITHMIQUE
        panel.add(new JLabel("Note Algorithmique :"));
        txtAlgo = new JTextField();
        panel.add(txtAlgo);

        // BOUTONS
        JButton btnCalculer = new JButton("Afficher Bulletin");
        JButton btnMembres = new JButton("Membres Groupe");
        JButton btnQuitter = new JButton("Quitter");

        panel.add(btnCalculer);
        panel.add(btnMembres);

        panel.add(btnQuitter);

        add(panel, BorderLayout.CENTER);

        // ZONE RESULTAT
        zoneResultat = new JTextArea();
        zoneResultat.setFont(new Font("Monospaced", Font.PLAIN, 14));
        zoneResultat.setEditable(false);

        JScrollPane scroll = new JScrollPane(zoneResultat);

        add(scroll, BorderLayout.SOUTH);

        // ACTION BOUTON BULLETIN
        btnCalculer.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String nom = txtNom.getText().trim();

                    if (nom.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Le nom est obligatoire !"
                        );
                        return;
                    }

                    double noteCsharp =
                            Double.parseDouble(txtCsharp.getText());

                    double noteJava =
                            Double.parseDouble(txtJava.getText());

                    double notePython =
                            Double.parseDouble(txtPython.getText());

                    double noteAlgo =
                            Double.parseDouble(txtAlgo.getText());

                    // VERIFICATION NOTES
                    if (
                            noteCsharp < 0 || noteCsharp > 20 ||
                            noteJava < 0 || noteJava > 20 ||
                            notePython < 0 || notePython > 20 ||
                            noteAlgo < 0 || noteAlgo > 20
                    ) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Les notes doivent être entre 0 et 20"
                        );

                        return;
                    }

                    // COEFFICIENTS
                    int coefCsharp = 2;
                    int coefJava = 2;
                    int coefPython = 2;
                    int coefAlgo = 4;

                    // MOYENNE
                    double somme =
                            (noteCsharp * coefCsharp) +
                            (noteJava * coefJava) +
                            (notePython * coefPython) +
                            (noteAlgo * coefAlgo);

                    int totalCoef =
                            coefCsharp +
                            coefJava +
                            coefPython +
                            coefAlgo;

                    double moyenne = somme / totalCoef;

                    // STATUT
                    String statut;

                    if (moyenne >= 10) {
                        statut = "ADMIS";
                    } else {
                        statut = "ECHOUE";
                    }

                    // MENTION
                    String mention;

                    if (moyenne >= 16) {
                        mention = "Très Bien";
                    }

                    else if (moyenne >= 14) {
                        mention = "Bien";
                    }

                    else if (moyenne >= 12) {
                        mention = "Assez Bien";
                    }

                    else if (moyenne >= 10) {
                        mention = "Passable";
                    }

                    else {
                        mention = "Insuffisant";
                    }

                    // AFFICHAGE VERTICAL
                    zoneResultat.setText("");

                    zoneResultat.append(
                            "╔══════════════════════════════════════╗\n"
                    );

                    zoneResultat.append(
                            "║         BULLETIN DE NOTES            ║\n"
                    );

                    zoneResultat.append(
                            "╠══════════════════════════════════════╣\n"
                    );

                    zoneResultat.append(
                            "Nom : " + nom + "\n\n"
                    );

                    zoneResultat.append(
                            "C# : " + noteCsharp + "\n"
                    );

                    zoneResultat.append(
                            "Java : " + noteJava + "\n"
                    );

                    zoneResultat.append(
                            "Python : " + notePython + "\n"
                    );

                    zoneResultat.append(
                            "Algorithmique : " + noteAlgo + "\n\n"
                    );

                    zoneResultat.append(
                            "Moyenne : " +
                                    String.format("%.2f", moyenne) + "\n"
                    );

                    zoneResultat.append(
                            "Mention : " + mention + "\n"
                    );

                    zoneResultat.append(
                            "Statut : " + statut + "\n"
                    );

                    zoneResultat.append(
                            "╚══════════════════════════════════════╝"
                    );

                }

                catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Veuillez entrer uniquement des nombres !"
                    );
                }

                catch (InputMismatchException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Erreur de saisie !"
                    );
                }
            }
        });

        // MEMBRES DU GROUPE
        btnMembres.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(
                        null,

                        "MEMBRES DU GROUPE\n\n" +

                        "- MANGOVO Joyce\n" +
                        "- KOUADIO Patricia\n" +
                        "- MOPENDZA Sabrina\n" +
                        "- NYANGEZI Benjamin\n" +
                        "- NKIE MONGO Precieux Fortuné"
                );
            }
        });

        // QUITTER
        btnQuitter.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {

        Bulletin app = new Bulletin();

        app.setVisible(true);
    }
}