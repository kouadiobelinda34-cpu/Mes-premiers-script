nom =""
while True:
    print("\nMenu:")
    print("1. Créer une variable")
    print("2. Modifier la variable")
    print("3. Afficher la variable")
    print("4. Quitter")

    choix = input("Entrez votre choix:")

    if choix == "1":
        nom = input("Entrez le nom")
    elif choix =="2":
        nom = input("Entrez le nouveau nom:")
    elif choix == "3":
        print("Nom =",nom)
    elif choix == "4":
        print("Au revoir")
        break
    else:
        print("choix invalide, essayer encore")
