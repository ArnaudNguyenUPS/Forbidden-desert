Auteurs : Rabuteau Raphaël, Arnaud Nguyen.

1- Les parties du sujets traitées :
    Le désert entièrement implémenté avec :
      - Tout les types de zones : 
         -ZoneQuelconque
         -Oasis (mirage compris)
         -ZoneCrash
         -Oeil ( oeil de la tempête )
         -Tunnels
         -Piste de décollage
         -Zones d'indices des pièces ( 8 en tout, 2 par pièces )

      - Les 3 actions du désert ventSouffle, vagueDeChaleur et tempeteSeDEchaine de probabilité respective 80%, 10%, 10%.

      - Présence de 2 à 4 joueurs, sans rôles ( nommés JoueursQuelconque)

      - Présence des 4 types de pièces

    Bonus : Malgré les recommandations des consignes, nous avons implémenté de pouvoir choisir entre 2 tunnels avec des boutons.


2- Choix d'architectures :

  Le projet suit une architecture MVC (Modèle-Vue-Contrôleur) :

    Modèle : Classes de données (Desert, Zone, Joueur, PieceMachine)
    Vue : VueDesert (affichage du plateau) et Fenetre (interface graphique)
    Contrôleur : Fenetre (gestion des interactions utilisateur)

  Plusieurs classes abstraites : 

    Zone (classe abstraite)
    ├── ZoneQuelconque
    ├── Oasis (avec gestion des mirages)
    ├── ZoneCrash
    ├── OeilTempete
    ├── Tunnel
    ├── PisteDecollage
    └── ZoneIndice

    Joueur (classe abstraite)
    └── JoueurQuelconque
        (Extensible : Archéologue, Alpiniste, Explorateur, Mécanicien, Navigateur, Porteur)

3- Problèmes présents non éliminés :

  - Lorsqu'une pièce apparait une fois les deux zones d'indices correspondantes explorées, il est possible qu'elle apparaisse sur la tempête si celle ci se trouve aux bonnes coordonnées.

4- Morceaux de codes écrits à plusieurs ou empruntés ailleurs

  - Les lignes 324 à 353 de Fenetre.java ont été écrites avec l'aide de Quentin Alves du groupe 2.
  - De même pour les lignes 170 à 190 de Fenetre.java où il nous a débuggé.