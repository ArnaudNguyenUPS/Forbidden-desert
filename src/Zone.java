import java.awt.Image;

abstract public class Zone {
    
    // true si explorée, false sinon
    private boolean explore;
    //Indique le nombre de tonne de sable sur la zone
    private int tonne_sable;
    //Coordonnée x tel que desert[x][y] 
    private int x;
    //Coordonnée y tel que desert[x][y] 
    private int y;

    public Zone(int x, int y, int t){
        this.explore = true;
        this.tonne_sable = t;
        this.x = x;
        this.y = y;
    }

    public int get_x(){return this.x;}
    public int get_y(){return this.y;}
    public void set_coord(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void set_explore(boolean b){this.explore=b;}
    public boolean get_explore(){return this.explore;}
    public void explore(){this.explore = true;}
    public int get_tonne_sable(){return this.tonne_sable;}
    public void set_tonne_sable(int t){this.tonne_sable = t;}
    public void ajoute_tonne_sable(int t){ this.tonne_sable+=t;}
    public boolean est_ensable(){ return this.tonne_sable >= 2;}
    public boolean a_du_sable(){return this.tonne_sable > 0;}
    public void creuser(){this.tonne_sable--;}

    //Fonctions particulières qui sont @Override
    public boolean a_eau(){return false;}
    public Constantes.TypePiece  get_typePiece(){return null;}
    public boolean get_col(){return false;}
    public boolean get_lig(){return false;}
    public PieceMachine get_piece(){return null;}
    public void zones_decouvertes(){}
    public int get_nbPieces(){return 0;}
    public void assemble_piece(PieceMachine piece){}
    public boolean explore_tunnel(){return false;}

    //Fonction abstract
    public abstract Constantes.TypeZone get_type();
    public abstract Image get_image();
    public abstract boolean est_accessible();
}