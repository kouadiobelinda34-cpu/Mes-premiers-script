note=float(input("entrez une note comprise entre 0 et 20: "))
if note>=0 and note<=20:
    fatigue=input("est vous fatigué ? repondez par oui ou non: ")
    if note >=10 and note<16:
        if fatigue=="oui"or "OUI":
            print("bravo! repose toi pour le moment mais il faut que tu essaie encore de te surpassé")
        elif fatigue=="non"or "NON":
            print("c'est une tres bonne chose d'avoir une telle note sans etre fatiquer . cela prouve que tu peux faire mieux")
        else:
            print("erreur! veuillez choisir entre oui et non")
    elif note>=16:
        if fatigue=="oui"or "OUI":
            print("tu peux deja etre fiere de toi!c'est du bon travail répose toi bien")
        elif fatigue=="non"or "NON":
            print("wow c'est deja une bonne note! meme si tu n'es pas fatigué, je te proposerais d'eviter le surmenage ")
        else :
            print("ERREUR: veuillez choisir entre oui ou non")
    else:
        if fatigue=="oui"or "OUI":
            print("je pense que tu devraie etre assez deçue de toi,tu dois ameliorer ton travail! mais comme tu es fatiqué répose toi")
        elif fatigue=="non"or"NON":
            print("ok ta note n'est pas superbe mais tu pourras changer ça, en fournissant plus d'effort") 
        else:
            print("ERREUR: veuillez choisir entre oui ou non")
else:
    print("ERREUR:pourriez vous entrer une note comprise entre 0 et 20")


            
    