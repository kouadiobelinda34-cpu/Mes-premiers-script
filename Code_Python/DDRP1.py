from math import *
import os
import sys
os.system("chcp 65001 > nul")
sys.stdout.reconfigure(encoding = 'utf-8')

choix = 0
ann = None  # ← valeur par défaut

while choix != 4:
    try:
        print()
        print("╔════════════════════════════════════╗")
        print("║         MENU GENERAL               ║")
        print("╠════════════════════════════════════╣")
        print("║ 1 - Saisir l'année académique      ║")
        print("║ 2 - Saisir le bulletin             ║")
        print("║ 3 - Membres du Groupe              ║")
        print("║ 4 - Quitter                        ║")
        print("╚════════════════════════════════════╝")

        choix = int(input("Votre choix : "))

        match choix:

            case 1:
                ann = int(input("Entrez l'année académique : "))

            case 2:
                # ── Vérification que l'année a été saisie ──
                if ann is None:
                    print("Veuillez d'abord saisir l'année académique (choix 1) !")
                    continue  # ← retourne au menu sans planter

                nom = input("Entrez le nom de l'étudiant : ")
                while nom.strip() == "":
                    print("Le nom de l'étudiant est obligatoire !")
                    nom = input("Entrez le nom de l'étudiant : ")

                coefCsharp = 2
                coefJava   = 2
                coefPython = 2
                coefAlgo   = 4

                def saisir_note(matiere):
                    while True:
                        try:
                            note = float(input(f"Entrez la note de {matiere} : "))
                            if 0 <= note <= 20:
                                return note
                            print("Saisir une note valide (de 0 à 20)")
                        except ValueError:
                            print("Veuillez entrer un nombre !")

                noteCsharp = saisir_note("C#")
                noteJava   = saisir_note("Java")
                notePython = saisir_note("Python")
                noteAlgo   = saisir_note("Algo")

                somme      = (noteCsharp*coefCsharp + noteJava*coefJava +
                              notePython*coefPython + noteAlgo*coefAlgo)
                totalCoef  = coefCsharp + coefJava + coefPython + coefAlgo
                moyenne    = somme / totalCoef
                mention    = "ADMIS" if moyenne >= 10 else "ÉCHOUÉ"

                W_MAT  = 10
                W_NOTE = 10
                W_COEF = 13

                def ligne(mat, note, coef):
                    m = str(mat).ljust(W_MAT)
                    n = str(note).ljust(W_NOTE)
                    c = str(coef).ljust(W_COEF)
                    return f"║ {m}║ {n}║ {c}║"

                sep_haut = "╔" + "═"*(W_MAT+2) + "╦" + "═"*(W_NOTE+2) + "╦" + "═"*(W_COEF+2) + "╗"
                sep_mid  = "╠" + "═"*(W_MAT+2) + "╬" + "═"*(W_NOTE+2) + "╬" + "═"*(W_COEF+2) + "╣"
                sep_bas  = "╚" + "═"*(W_MAT+2) + "╩" + "═"*(W_NOTE+2) + "╩" + "═"*(W_COEF+2) + "╝"
                larg_tot = W_MAT + W_NOTE + W_COEF + 8

                print()
                print("╔" + "═"*larg_tot + "╗")
                print(f"║ {f'BULLETIN DE NOTES {ann}'.center(larg_tot-2)} ║")
                print(f"║ {'Élève : ' + nom.ljust(larg_tot-10)} ║")
                print(sep_haut)
                print(ligne("Matière", "Note /20", "Coefficient"))
                print(sep_mid)
                print(ligne("C#",     noteCsharp, coefCsharp))
                print(ligne("Java",   noteJava,   coefJava))
                print(ligne("Python", notePython, coefPython))
                print(ligne("Algo",   noteAlgo,   coefAlgo))
                print(sep_bas)
                print(f"║ {'Moyenne : ' + f'{moyenne:.2f}/20'.ljust(larg_tot-12)} ║")
                print(f"║ {'Mention : ' + mention.ljust(larg_tot-12)} ║")
                print("╚" + "═"*larg_tot + "╝")

            case 3:
                print("╔═══════════════════════════════════════╗")
                print("║        MEMBRES DU GROUPE              ║")
                print("╠═══════════════════════════════════════╣")
                print("║ - MANGOVO Joyce                       ║")
                print("║ - KOUADIO Patricia                    ║")
                print("║ - MOPENDZA Sabrina                    ║")
                print("║ - NYANGEZI Benjamin                   ║")
                print("║ - NKIE MONGO Precieux Fortuné         ║")
                print("╚═══════════════════════════════════════╝")

            case 4:
                print("Programme terminé.")

            case _:
                print("Choix invalide !")

    except ValueError:
        print("Veuillez entrer un nombre valide !")