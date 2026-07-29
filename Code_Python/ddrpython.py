nom = ""
prenom = ""
age = ""
taille = ""
choix = 0
affich = 0

print("Etes vous un(e) étudiant(e) ?")
print("1- OUI")
print("2- NON")

while (choix != 1 and choix != 2):
    choix = int(input("Faites votre choix : "))
    if (choix == 1):
        nom = input("Entrez votre nom : ")
        prenom = input("Entrez votre prénom(s) : ")
        age = int(input("Entrez votre age : "))
        taille = float(input("Entrez votre taille : "))

        print("Voulez vous afficher les informations de l'étudiant(e)")
        print("1- OUI")
        print("2- NON")

        while (affich != 1 and affich != 2):
            affich = int(input("Faites votre choix :"))
            if (affich == 2):
                print("Merci de bien vouloir accéder à la salle")
                print("Aurevoir")
            elif(affich == 1):
                print("\n=======Fichier complet de l'étudiant(e)======= :")
                print("Nom : ", nom)
                print("Prénom(s) : ", prenom)
                print("Age : ", age)
                print("Taille : ", taille)
                print("Statut : Etudiant(e)")
                print("===================================================")
                print("Aurevoir")
            else:
                print("choix invalide, réessayez en faisant votre choix entre 1 et 2")
    elif(choix == 2):
        print("Cela ne rélève pas de notre competence")
        print("Rédirigez vous à la réception.")
    else:
        print("choix invalide, réessayez enfaisant votre choix entre 1 et 2")
