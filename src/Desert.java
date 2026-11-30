import java.util.Random;

public class Desert {
    private Zone[][] desert;
    private Joueur[] tabJoueur;
    private PieceMachine[] tabPieceMachines;
    private int nbJoueur;
    private double lvlTempete;
    private int tonneSable;
    private int x_tempete;
    private int y_tempete;
    private int x_piste;
    private int y_piste;
    private int tourActuel;
    

    public Desert(double lvlTempete, int nbJoueur){
        this.desert = new Zone[Constantes.tailleGrille][Constantes.tailleGrille];
        this.tabJoueur = new Joueur[nbJoueur];
        this.tabPieceMachines = new PieceMachine[Constantes.nbPieceMachine];
        this.nbJoueur = nbJoueur;
        this.lvlTempete = lvlTempete;
        this.tonneSable = 0;
        this.x_tempete = 2;
        this.y_tempete = 2;
        this.tourActuel = 0;
        this.desert[this.x_tempete][this.y_tempete] = new OeilTempete(this.x_tempete,this.y_tempete,0);
        placer_zones_speciales();
        for(int i=0; i<Constantes.tailleGrille;i++){
            for(int k=0;k<Constantes.tailleGrille;k++){
                if(this.desert[i][k]==null){
                    this.desert[i][k] = new ZoneQuelconque(i,k,0);
                }
            }
        }
        init_sable();
    }

    //Vérifie si il y a une zone du même type dans la ligne et la colonne pour une meilleure répartition des oasis sur le terrain
    private boolean verif_zone(int x, int y, Constantes.TypeZone type){
        for(int i=0;i<Constantes.tailleGrille;i++){
            Zone z_lig = this.desert[x][i];
            Zone z_col = this.desert[i][y];
            if(!(z_lig==null)){
                if(z_lig.get_type() == type){
                    return true;
                }
            }
            if(!(z_col==null)){
                if(z_col.get_type() == type){
                    return true;
                }
            }
        }
        return false;
    }

    //Vérifie si il y a une zoneInd avec la même piece dans la ligne et la colonne pour une meilleure répartition des oasis sur le terrain
    private boolean verif_zoneInd(int x, int y, Constantes.TypePiece type){
        for(int i=0;i<Constantes.tailleGrille;i++){
            Zone z_lig = this.desert[x][i];
            Zone z_col = this.desert[i][y];
            if(!(z_lig==null)){
                if(z_lig.get_typePiece() == type){
                    return true;
                }
            }
            if(!(z_col==null)){
                if(z_col.get_typePiece() == type){
                    return true;
                }
            }
        }
        return false;
    }

    //PLace Oasis et les réparti correctement et aléatoirement à travers le plateau, place zone crash aléatoirement
    private void placer_zones_speciales(){
        Random random = new Random();
        int nb_zone_speciale = Constantes.nbOasis + Constantes.nbZoneCrash + Constantes.nbTunnel + Constantes.nbPisteDecollage;
        for(int i=0; i<nb_zone_speciale;i++){
            int x = random.nextInt(Constantes.tailleGrille);
            int y = random.nextInt(Constantes.tailleGrille);
            Constantes.TypeZone type;
            switch(i){
                case 0,1,2 : type = Constantes.TypeZone.OASIS; break;
                case 3,4,5 : type = Constantes.TypeZone.TUNNEL; break;
                case 6,7,8,9,10,11,12,13 : 
                default : type = Constantes.TypeZone.CRASH;
            }
            while(!(this.desert[x][y] == null) || verif_zone(x,y,type)){
                x = random.nextInt(Constantes.tailleGrille);
                y = random.nextInt(Constantes.tailleGrille);
            }
            if(i<Constantes.nbOasis){
                if(i==(Constantes.nbOasis-1)){
                    this.desert[x][y] = new Oasis(x, y, 0,true);
                }
                else{
                    this.desert[x][y] = new Oasis(x, y, 0,false);
                }
                
            }
            else if(i>=Constantes.nbOasis && i<(nb_zone_speciale-Constantes.nbZoneCrash-Constantes.nbPisteDecollage)){
                this.desert[x][y] = new Tunnel(x, y, 0);
            }
            else if(i>=(nb_zone_speciale-Constantes.nbZoneCrash-Constantes.nbPisteDecollage) && i<(nb_zone_speciale-Constantes.nbZoneCrash)){
                this.desert[x][y] = new PisteDecollage(x, y, 0);
                this.x_piste = x;
                this.y_piste = y;
            }
            else{
                this.desert[x][y] = new ZoneCrash(x, y, 0);
                place_joueur_crash(x, y);
            }
        }
        Constantes.TypePiece[] toutesLesPieces = Constantes.TypePiece.values();
        PieceMachine piece;
        for(int k=0;k<Constantes.nbPieceMachine;k++){
            Constantes.TypePiece type = toutesLesPieces[k];
            piece = new PieceMachine(-1, -1, type);
            for(int j=0;j<2;j++){
                int x = random.nextInt(Constantes.tailleGrille);
                int y = random.nextInt(Constantes.tailleGrille);
                while(!(this.desert[x][y] == null) || verif_zoneInd(x,y,type)){
                    x = random.nextInt(Constantes.tailleGrille);
                    y = random.nextInt(Constantes.tailleGrille);
                }
                piece.set_coord(x, y);
                if(j==0){
                    this.desert[x][y] = new ZoneIndice(x, y, 0,piece, true, false);
                }
                else{
                    this.desert[x][y] = new ZoneIndice(x, y, 0,piece, false, true);
                }
            }
        }

    }

    //Créer et PLace les joueurs sur la zone de crash au début de la partie
    //Va aussi atribuer l'ordre des joueurs et leurs rôles
    private void place_joueur_crash(int x, int y){
        for(int i = 0;i<this.nbJoueur;i++){
            this.tabJoueur[i] = new JoueurQuelconque(x,y);
        }
    }

    //Lance une action du désert selon les probabilités choisies :
    //D'apres les règles du jeu de société, on a 31 cartes tempêtes, dont 3 "La tempete se déchaine", 4 "vague de chaleur", et donc le reste 26 cartes tempêtes.
    // Les probabilités sont donc respectivement de : 3/31 ~ 10%, 4/31 ~ 10%, 26/31 ~80%
    public void actionDesert(){
        Random random = new Random();
        int nbActions = this.get_lvlTempete();
        while(nbActions > 0){
            int proba = random.nextInt(100);
            if(proba < 10){
                this.tempeteSeDechaine();
            }
            else if(proba < 20){
                this.vagueChaleur();
            }
            else{
                this.ventSouffle();
            }
            nbActions--;
        }
        System.out.println("x_joueur_vent_souffle :" + this.tabJoueur[0].get_x());
        System.out.println("y_joueur_vent_souffle :" + this.tabJoueur[0].get_y());
    };

    //Lance l'action "vague de chaleur"
    private void vagueChaleur(){
        for(int i=0;i<this.get_nbJoueur();i++){
            Joueur j = this.tabJoueur[i];
            if(!get_zone(j.get_x(), j.get_y()).explore_tunnel()){
                this.tabJoueur[i].boit();
            } 
        }
    }

    //Lance l'action "la tempête se déchaine", contrairement au jeux de société, le niveau de la tempête ne monte que de 0.5
    private void tempeteSeDechaine(){
        this.lvlTempete+= 0.5;
    }

    //Lance l'action "le vent souffle"
    private void ventSouffle(){
        Random random = new Random();
        // -1 à -3 pour le nord, 1 à 3 pour le sud
        int sud_nord = random.nextInt(7) - 3;
        // -1 à -3 pour le est, 1 à 3 pour le ouest
        int est_ouest = random.nextInt(7) - 3;
        //vrai pour sud/nord, faux pour est_ouest;
        boolean direction = random.nextBoolean();
        while(sud_nord == 0 || est_ouest == 0){
            sud_nord = random.nextInt(7) - 3;
            est_ouest = random.nextInt(7) - 3;
        }
        int deplacement = 0;
        System.out.println("direction :");
        System.out.println(direction); //tests
        if(direction){
            System.out.println("sud_nord :");
            System.out.println(sud_nord); //test
            deplacement = renvoie_verif_coord(direction, sud_nord);
            System.out.println("deplacement :");
            System.out.println(deplacement);
        }
        else{
            System.out.println("est_ouest :");
            System.out.println(est_ouest); //test
            deplacement = renvoie_verif_coord(direction, est_ouest);
            System.out.println("deplacement :");
            System.out.println(deplacement);
        }
        permute_zones_oeil(deplacement, direction);
    }

    private void permute_zones_oeil(int deplacement,boolean direction){
        int plus_moins = 0;
        if(deplacement > 0){
            plus_moins = -1;
        }
        else{
            plus_moins = 1;
        }

        while(deplacement!=0){
            if(direction){
                int futur_x_tempete = this.x_tempete - plus_moins;
                int futur_x_joueur = this.x_tempete ;
                modifie_coord_joueurs_pieces_tempete(futur_x_tempete, this.y_tempete, futur_x_joueur, this.y_tempete);
                Zone temp = get_zone(futur_x_tempete, this.y_tempete);
                temp.set_coord(futur_x_joueur, this.y_tempete);
                this.desert[futur_x_tempete][this.y_tempete] = this.desert[this.x_tempete][this.y_tempete];
                this.desert[this.x_tempete][this.y_tempete] = temp;
                this.desert[this.x_tempete][this.y_tempete].ajoute_tonne_sable(1);
                this.tonneSable++;
                this.x_tempete = futur_x_tempete;
            }
            else{
                int futur_y_tempete = this.y_tempete - plus_moins;
                int futur_y_joueur = this.y_tempete ;
                Zone temp = get_zone(this.x_tempete, futur_y_tempete);
                temp.set_coord(this.x_tempete,futur_y_joueur);
                modifie_coord_joueurs_pieces_tempete(this.x_tempete, futur_y_tempete, this.x_tempete, futur_y_joueur);
                this.desert[this.x_tempete][futur_y_tempete] = this.desert[this.x_tempete][this.y_tempete];
                this.desert[this.x_tempete][this.y_tempete] = temp;
                this.desert[this.x_tempete][this.y_tempete].ajoute_tonne_sable(1);
                this.tonneSable++;
                this.y_tempete = futur_y_tempete;
            }
            deplacement += plus_moins;
        }
    }

    // Renvoie le déplacement maximum autorisé 
    private int renvoie_verif_coord(boolean direction,int deplacement){
        if(direction){
            int futur_x = this.x_tempete + deplacement;
            if(futur_x >= 0 && futur_x < Constantes.tailleGrille){
                return deplacement;
            }
            else{
                if(futur_x < 0){ return -this.x_tempete;}
                else{ return Constantes.tailleGrille - this.x_tempete - 1 ;}
            }
        }
        else{
            int futur_y = this.y_tempete + deplacement;
            if(futur_y >= 0 && futur_y < Constantes.tailleGrille){
                return deplacement;
            }
            else{
                if(futur_y < 0){ return -this.y_tempete;}
                else{ return Constantes.tailleGrille - this.y_tempete - 1;}
            }
        }

    }

    public void modifie_coord_joueurs_pieces_tempete(int x_zone, int y_zone, int futur_x_joueur, int futur_y_joueur){
        Joueur[] tab = this.get_joueurs_zone(x_zone, y_zone).get_obj1();
        int n = this.get_joueurs_zone(x_zone, y_zone).get_obj2();
        Couple<PieceMachine[],Integer> couple_piece = this.get_piece_zone(x_zone, y_zone);
        int nb_pieces = couple_piece.get_obj2();
        PieceMachine[] tab_pieces = couple_piece.get_obj1();
        for(int i=0;i<n;i++){
            tab[i].set_x(futur_x_joueur);
            tab[i].set_y(futur_y_joueur);
        }
        for(int i=0;i<nb_pieces;i++){
            tab_pieces[i].set_coord(futur_x_joueur,futur_y_joueur);
        }
    }

    //Met 1 tonne de sables aux cases attendus pour commencer le jeu
    private void init_sable(){
        this.desert[0][2].ajoute_tonne_sable(1);
        this.desert[1][1].ajoute_tonne_sable(1);
        this.desert[1][3].ajoute_tonne_sable(1);
        this.desert[2][0].ajoute_tonne_sable(1);
        this.desert[2][4].ajoute_tonne_sable(1);
        this.desert[3][1].ajoute_tonne_sable(1);
        this.desert[3][3].ajoute_tonne_sable(1);
        this.desert[4][2].ajoute_tonne_sable(1);
        this.tonneSable +=8;
    }

    public Zone get_zone(int i, int j){
        return this.desert[i][j];
    }

    public int get_lvlTempete(){ return (int)this.lvlTempete;}

    public int get_tonneSable(){ return this.tonneSable;}

    public boolean a_perdu(){
        if(this.tonneSable >= 43 || this.lvlTempete >= 7){
            return true;
        }
        else{
            return joueur_meurt_soif();
        }
    }

    public boolean a_gagne(){
        Zone piste = get_zone(x_piste,y_piste);
        int nbPiece = piste.get_nbPieces();
        return (nbPiece == Constantes.nbPieceMachine) && joueurs_reunis_piste();
    }

    private boolean joueur_meurt_soif(){
        for(int i=0;i<this.nbJoueur;i++){
            if(this.tabJoueur[i].meurt_soif()){
                return true;
            }
        }
        return false;
    }

    public Joueur[] get_tabJoueur(){
        return this.tabJoueur;
    }

    public int get_nbJoueur(){
        return this.nbJoueur;
    }

    //Renvoie tout mles joueurs sur la zone et leur nombre
    public Couple<Joueur[],Integer> get_joueurs_zone(int x_coord_zone, int y_coord_zone){
        Joueur[] tab = new Joueur[this.nbJoueur];
        int n = 0;
        for(int i=0;i<nbJoueur;i++){
            Joueur j = this.tabJoueur[i];
            if(j.get_x() == x_coord_zone && j.get_y() == y_coord_zone){
                tab[n] = j;
                n++;
            }
        }
        return new Couple<>(tab,n);
    }

    public boolean joueurs_reunis_piste(){
        return get_joueurs_zone(this.x_piste, this.y_piste).get_obj2() == this.nbJoueur;
    }

    public boolean pret_a_assembler(){
        if(joueurs_reunis_piste()){
            int nbPiece = 0;
            for(int i=0;i<this.nbJoueur;i++){
                nbPiece+=this.tabJoueur[i].get_nbPieceMachine();
            }
            return nbPiece==Constantes.nbPieceMachine;
        }
        return false;
    }

    public void creuser(int x, int y){
        this.desert[x][y].creuser();
    }

    public void explorer(int x, int y){
        this.desert[x][y].explore();
    }

    //Renvoie le tableau des zones du type en paramètre, et le nombre de zones
    public Couple<Zone[],Integer> get_tab_type_zone(Constantes.TypeZone type){
        Zone[] result = new Zone[Constantes.tailleGrille*Constantes.tailleGrille];
        int n = 0;
        for(int i=0; i<Constantes.tailleGrille;i++){
            for(int k=0;k<Constantes.tailleGrille;k++){
                if(this.desert[i][k].get_type()==type){
                    result[n] = this.desert[i][k];
                    n++;
                }
            }
        }
        return new Couple<>(result,n);
    }

    //Fonction pour l'affichage de choix de tunnels
    public Couple<Zone[],Integer> get_tunnel_accessible(int x_actuel,int y_actuel){
        Couple<Zone[],Integer> couple = get_tab_type_zone(Constantes.TypeZone.TUNNEL);
        int nb_tunnel = 0;
        Zone[] tab = couple.get_obj1();
        Zone[] tab_tunnel = new Zone[Constantes.nbTunnel-1]; //car on enleve le tunnel sur lequel on est
        for(int i=0;i<couple.get_obj2();i++){
            if((tab[i].get_explore() && tab[i].est_accessible()) && !(tab[i].get_x()==x_actuel && tab[i].get_y()==y_actuel)){
                tab_tunnel[nb_tunnel]=tab[i];
                nb_tunnel++;
            }
        }
        return new Couple<>(tab_tunnel,nb_tunnel);
    }

    public int get_nb_tunnels_accessibles(){
        Joueur j = get_joueur_actuel();
        int x_actuel = j.get_x();
        int y_actuel = j.get_y();
        return get_tunnel_accessible(x_actuel, y_actuel).get_obj2();
    }

    public Couple<Zone[],Zone[]> comparer_zoneInd(){
        Couple<Zone[],Integer> couple = get_tab_type_zone(Constantes.TypeZone.INDICE);
        Zone[] tab = couple.get_obj1();
        int n = couple.get_obj2();
        Zone[] tabCol = new Zone[Constantes.nbPieceMachine];
        Zone[] tabLig = new Zone[Constantes.nbPieceMachine];
        for(int i=0;i<n;i++){
            Zone zone = tab[i];
            if(zone.get_col()){
                tabCol[zone.get_piece().get_indice_tab()] = zone;
            }
            else if(zone.get_lig()){
                tabLig[zone.get_piece().get_indice_tab()] = zone;
            }
        }
        return new Couple<Zone[],Zone[]>(tabLig, tabCol);
    }

    //Il faut appeler cette fonction dès que l'on appuie sur le bouton du milieu pour explorer une case
    public void mettre_a_jour_pieces_visibles(){
        Couple<Zone[],Zone[]> couple = comparer_zoneInd();
        Zone[] tabLig = couple.get_obj1();
        Zone[] tabCol = couple.get_obj2();
        for(int i=0;i<Constantes.nbPieceMachine;i++){
            Zone indLig = tabLig[i];
            Zone indCol = tabCol[i];
            if((indLig.get_explore() && indCol.get_explore()) && this.tabPieceMachines[i]==null){
                indLig.zones_decouvertes();
                indCol.zones_decouvertes();
                this.tabPieceMachines[i]= new PieceMachine(indLig.get_x(), indCol.get_y(), indLig.get_typePiece());  
            }
        }
    }

    //Renvoie toutes les pieces sur la zone et leur nombre
    public Couple<PieceMachine[],Integer> get_piece_zone(int x_coord_zone, int y_coord_zone){
        PieceMachine[] tab = new PieceMachine[Constantes.nbPieceMachine];
        int n = 0;
        for(int i=0;i<Constantes.nbPieceMachine;i++){
            PieceMachine p = this.tabPieceMachines[i];
            if(!(p==null)){
                if(p.get_x() == x_coord_zone && p.get_y() == y_coord_zone){
                    tab[n] = p;
                    n++;
                }
            }  
        }
        return new Couple<>(tab,n);
    }

    public void piece_ramasse(PieceMachine piece){
        Joueur j = get_joueur_actuel();
        for(int i =0;i<Constantes.nbPieceMachine;i++){
            if(this.tabPieceMachines[i]==piece){
                piece.ramasse();
                j.ramasse_piece(piece);
                piece.set_coord(-1, -1);
            }
        }
    }

    public void ajoute_tour(){
        this.tourActuel++;
    }

    public Joueur get_joueur_actuel(){
        return this.tabJoueur[this.tourActuel%this.nbJoueur];
    }

    public PieceMachine[] get_tabPieceMachine(){return this.tabPieceMachines;}
}
