java1=float(input("entez votre notes des dst en java: "))
java2=float(input("entrez votre note de java  des examens: "))
coefj=int(input("entrez le coefficient de java: "))
java=java1*coefj+java2*coefj/coefj*2
if java>=16:
    print("tres bien")
elif java>=14:
    print("bien")
elif java>=12:
    print("assez bien")
elif java>=10:
    print("passable")
elif java<10 and java>=0:
    print("insuffisant")
else:
    print("erreur")