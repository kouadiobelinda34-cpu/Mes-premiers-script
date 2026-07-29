from tkinter import *
from tkinter import messagebox


class Bulletin:

    def __init__(self, root):

        self.root = root
        self.root.title("Bulletin de Notes")
        self.root.geometry("700x700")
        self.root.configure(bg="white")

        # TITRE
        titre = Label(
            root,
            text="BULLETIN DE NOTES",
            font=("Arial", 24, "bold"),
            fg="blue",
            bg="white"
        )

        titre.pack(pady=20)

        # FRAME PRINCIPAL
        frame = Frame(root, bg="white")
        frame.pack(pady=10)

        # NOM
        Label(
            frame,
            text="Nom de l'élève :",
            font=("Arial", 12),
            bg="white"
        ).grid(row=0, column=0, padx=10, pady=10)

        self.txtNom = Entry(frame, width=30)
        self.txtNom.grid(row=0, column=1)

        # C#
        Label(
            frame,
            text="Note C# :",
            font=("Arial", 12),
            bg="white"
        ).grid(row=1, column=0, padx=10, pady=10)

        self.txtCsharp = Entry(frame, width=30)
        self.txtCsharp.grid(row=1, column=1)

        # JAVA
        Label(
            frame,
            text="Note Java :",
            font=("Arial", 12),
            bg="white"
        ).grid(row=2, column=0, padx=10, pady=10)

        self.txtJava = Entry(frame, width=30)
        self.txtJava.grid(row=2, column=1)

        # PYTHON
        Label(
            frame,
            text="Note Python :",
            font=("Arial", 12),
            bg="white"
        ).grid(row=3, column=0, padx=10, pady=10)

        self.txtPython = Entry(frame, width=30)
        self.txtPython.grid(row=3, column=1)

        # ALGORITHMIQUE
        Label(
            frame,
            text="Note Algorithmique :",
            font=("Arial", 12),
            bg="white"
        ).grid(row=4, column=0, padx=10, pady=10)

        self.txtAlgo = Entry(frame, width=30)
        self.txtAlgo.grid(row=4, column=1)

        # BOUTONS
        btnCalculer = Button(
            frame,
            text="Afficher Bulletin",
            command=self.afficher_bulletin,
            width=20,
            bg="lightblue"
        )

        btnCalculer.grid(row=5, column=0, pady=20)

        btnMembres = Button(
            frame,
            text="Membres Groupe",
            command=self.membres_groupe,
            width=20,
            bg="lightgreen"
        )

        btnMembres.grid(row=5, column=1)

        btnQuitter = Button(
            frame,
            text="Quitter",
            command=root.quit,
            width=20,
            bg="tomato"
        )

        btnQuitter.grid(row=6, column=0, columnspan=2, pady=10)

        # ZONE RESULTAT
        self.zoneResultat = Text(
            root,
            width=70,
            height=20,
            font=("Courier New", 12)
        )

        self.zoneResultat.pack(pady=20)

    # FONCTION BULLETIN
    def afficher_bulletin(self):

        try:

            nom = self.txtNom.get().strip()

            if nom == "":
                messagebox.showerror(
                    "Erreur",
                    "Le nom est obligatoire !"
                )
                return

            noteCsharp = float(self.txtCsharp.get())
            noteJava = float(self.txtJava.get())
            notePython = float(self.txtPython.get())
            noteAlgo = float(self.txtAlgo.get())

            # VERIFICATION NOTES
            if (
                noteCsharp < 0 or noteCsharp > 20 or
                noteJava < 0 or noteJava > 20 or
                notePython < 0 or notePython > 20 or
                noteAlgo < 0 or noteAlgo > 20
            ):

                messagebox.showerror(
                    "Erreur",
                    "Les notes doivent être entre 0 et 20"
                )

                return

            # COEFFICIENTS
            coefCsharp = 2
            coefJava = 2
            coefPython = 2
            coefAlgo = 4

            # MOYENNE
            somme = (
                noteCsharp * coefCsharp +
                noteJava * coefJava +
                notePython * coefPython +
                noteAlgo * coefAlgo
            )

            totalCoef = (
                coefCsharp +
                coefJava +
                coefPython +
                coefAlgo
            )

            moyenne = somme / totalCoef

            # STATUT
            if moyenne >= 10:
                statut = "ADMIS"
            else:
                statut = "ECHOUE"

            # MENTION
            if moyenne >= 16:
                mention = "Très Bien"

            elif moyenne >= 14:
                mention = "Bien"

            elif moyenne >= 12:
                mention = "Assez Bien"

            elif moyenne >= 10:
                mention = "Passable"

            else:
                mention = "Insuffisant"

            # AFFICHAGE
            self.zoneResultat.delete(1.0, END)

            bulletin = (
                "╔══════════════════════════════════════╗\n"
                "║         BULLETIN DE NOTES            ║\n"
                "╠══════════════════════════════════════╣\n"
                f"Nom : {nom}\n\n"
                f"C# : {noteCsharp}\n"
                f"Java : {noteJava}\n"
                f"Python : {notePython}\n"
                f"Algorithmique : {noteAlgo}\n\n"
                f"Moyenne : {moyenne:.2f}\n"
                f"Mention : {mention}\n"
                f"Statut : {statut}\n"
                "╚══════════════════════════════════════╝"
            )

            self.zoneResultat.insert(END, bulletin)

        except ValueError:

            messagebox.showerror(
                "Erreur",
                "Veuillez entrer uniquement des nombres !"
            )

    # MEMBRES DU GROUPE
    def membres_groupe(self):

        messagebox.showinfo(
            "Membres Groupe",

            "MEMBRES DU GROUPE\n\n"

            "- MANGOVO Joyce\n"
            "- KOUADIO Patricia\n"
            "- MOPENDZA Sabrina\n"
            "- NYANGEZI Benjamin\n"
            "- NKIE MONGO Precieux Fortuné"
        )


# EXECUTION
root = Tk()

app = Bulletin(root)

root.mainloop()