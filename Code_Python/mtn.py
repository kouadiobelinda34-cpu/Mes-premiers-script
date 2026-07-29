choix = 0
chx = 0
num = ""
mont = ""
fe = ""
fet = ""
fi = ""
pin = ""
cchx = ""

print("\nMenu :")
print("1- Consulter le solde")
print("2- Transfert d'argent")
print("3- Paiement de facture")
print("4- Achat de crédit")
print("5- Quitter")

while (choix != 5):
    choix = int(input("Entrez votre choix : "))
    if (choix == 2):
        print("Transfert d'argent")
        num = input("Entrez le numero de téléphone du destinataire : ")
        mont = int(input("Entrez le montant : "))
        pin = int(input("Entrez votre code PIN pour confirmer l'achat : "))
        print("Transfert d'argent confirmé :")
        print("Vous avez envoyé",mont, "FCFA au numéro", num)
        break
    elif(choix == 3):
        print("Paiement de facture")
        print("1- Eau")
        print("2- Electricité")
        print("3- Internet")
        while (chx != 1 and chx != 2 and chx!= 3):
            print("Choix invalide")
            chx = int(input("Entrez votre choix : "))
            if (chx == 1):
                fe = int(input("Entrez le numero de facture : "))
                mont = int(input("Entrez le montant : "))
                pin = int(input("Entrez votre code PIN pour confirmer l'achat : "))
                print(f"Paiement confirmé, pour la facture {fe} au prix de {mont} FCFA ")
                break
            elif (chx == 2):
                fet = int(input("Entrez le numero de facture : "))
                mont = int(input("Entrez le montant : "))
                pin = int(input("Entrez votre code PIN pour confirmer l'achat : "))
                print(f"Paiement confirmé, pour la facture {fet} au prix de {mont} FCFA ")
                break
            elif(chx == 3):
                fi = int(input("Entrez le numero de facture : "))
                mont = int(input("Entrez le montant : "))
                pin = int(input("Entrez votre code PIN pour confirmer l'achat : "))
                print(f"Paiement confirmé, pour la facture {fi} au prix de {mont} FCFA ")
                break
            else:
                print("choix invalide")
    elif (choix == 4):
        print("Achat de credit")
        print("1- Pour mon numero")
        print("2- Pour autrui")
        while (cchx != 4):
            print("choix invalide")
            cchx = int(input("Entrez votre choix : "))
            if (cchx == 1):
                mont = int(input("Entrez le montant : "))
                pin = int(input("Entrez votre code PIN pour confirmer l'achat : "))
                print(f"votre achat de crédit de XAF {mont} FCFA a été réalisé avec succes")
            elif (cchx == 2):
                mont = int(input("Entrez le montant : "))
                num = int(input("Entrez le numero de téléphone du destinataire : "))
                pin = int(input("Entrez votre code PIN pour confirmer l'achat : "))
                print(f"Votre achat de crédit de XAF {mont} FCFA a été réalisé avec succes au {num}")
            else:
                print("Choix invalide")
    elif (choix == 5):
        break







