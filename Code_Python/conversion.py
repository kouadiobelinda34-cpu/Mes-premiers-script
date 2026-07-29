choix = 0
choix2 = 0
print("======Bienvenu sur le convertisseur de température=====")
print("╔═════════════════════════════╗")
print("║        MENU GENERAL         ║")
print("╠═════════════════════════════╣")
print("║ 1- Oui                      ║")
print("║                             ║")
print("║ 2- Non                      ║")
print("║                             ║")
print("╚═════════════════════════════╝")
choix = int(input("Voulez vous commencer oui ou non ? :"))
while choix != 2:
    print("Quelle conversion voulez-vous faire ?")
    print("╔═════════════════════════════╗")
    print("║          CONVERSION         ║")
    print("╠═════════════════════════════╣")
    print("║ 1- Celsius ==> Fahrenheit   ║")
    print("║                             ║")
    print("║ 2- Fahrenheit ==> Celsius   ║")
    print("║                             ║")
    print("╚═════════════════════════════╝")
    while (choix2 != 1 or choix2 != 2):
        choix2 = int(input("Entrez votre choix :"))
        while True:
            try:
                if (choix2 == 1):
                    c = float(input("Entrez la valeur de la température :"))
                    co = (c*(9/5)) + 32
                    print(f"{c} °C ==> {co} °F ")
                elif (choix2 == 2):
                    f = float(input("Entrez la valeur de la température :"))
                    fo = (f-32)*(5/9)
                    print(f"{f} °F ==> {fo} °C")
                else:
                    print("Erreur")
            except ValueError :
                print("Veuillez entrer un nombre valide!!!")
                choix2 = int(input("Entrez votre choix :"))
            

    


