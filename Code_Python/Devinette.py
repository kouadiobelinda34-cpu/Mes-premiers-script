import random
def jouer():
    print("="*40)
    print("🎲 JEU DE DEVINETTE 🎲")
    print("="*40)

    print("\nChoisis une difficulté :")
    print(" 1-Facile (1 a 20, 8 essais)")
    print(" 2-Moyen (1 a 50, 6 essais)")
    print(" 3-Difficile (1 a 100, 5 essais)")
    choix = input("\nTon choix (1/2/3) :")

    if choix == "1":
        maximum, essais_max = 20, 8
    elif choix == "3":
        maximum, essais_max = 100, 5
    else:
        maximum, essais_max = 50, 6
    
    nombre_secret = random.randint(1, maximum)
    essais = 0
    print(f"\nJ'ai choisi unnombre entre 1 et {maximum}.")
    print(f"Tu as {essais_max} essais. Bonne chance! \n")

    while essais < essais_max:
        essais_restants = essais_max - essais
        try:
            proposition = int(input(f"[{essais_restants} essai(s) restants] Ton nombre :"))
        except ValueError:
            print("⚠ Entre un nombre entier !\n")
            continue
        essais += 1
        if proposition == nombre_secret:
            print(f"\n🎉 Bravo ! Tu as trouvé {nombre_secret} en {essais} essai(s) !")
            break
        elif proposition < nombre_secret:
            print("Trop petit")
        else:
            print("Trop grand")
        
        if essais == essais_max:
            if nombre_secret % 2 == 0 :
                print("Indice : le nombre est pair")
            else:
                print("Indice : le nombre est impair")
        else:
            print(f"\n😔 Perdu ! le nombre etait {nombre_secret}")
        again = input("\nRejouer ? (o/n) :").lower()
        if again == "o":
            jouer()
        else:
            print("\nMerci d'avoir joué ! 👋")
jouer()

