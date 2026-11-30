import java.awt.Image;

public abstract class Joueur {

    private int x;
    private int y;
    private int lvlEau;
    private PieceMachine[] tabPieceMachines;
    private int nbPieceMachine;

    public Joueur(int x, int y){
        this.x = x;
        this.y = y;
        this.lvlEau = Constantes.lvlEau;
        this.tabPieceMachines = new PieceMachine[Constantes.nbPieceMachine];
        this.nbPieceMachine =0;
    }

    public void deplace_nord(){
        this.x--;
    }

    public void deplace_sud(){
        this.x++;
    }

    public void deplace_ouest(){
        this.y--;
    }

    public void deplace_est(){
        this.y++;
    }

    public int get_x(){
        return this.x;
    }

    public int get_y(){
        return this.y;
    }

    public void set_x(int x){
        this.x = x;
    }

    public void set_y(int y){
        this.y = y;
    }

    public void set_coord(int new_x,int new_y){
        this.x = new_x;
        this.y = new_y;
    }
    public int get_lvlEau(){return this.lvlEau;}
    public void boit(){this.lvlEau--;}
    public void trouve_eau(){this.lvlEau+=2;}
    public boolean meurt_soif(){return this.lvlEau <=0;}
    public void ramasse_piece(PieceMachine piece){
       this.tabPieceMachines[this.nbPieceMachine] = piece;
       this.nbPieceMachine++;
    }
    public PieceMachine[] get_tabPieceMachines(){
        return this.tabPieceMachines;
    }
    public int get_nbPieceMachine(){
        return this.nbPieceMachine;
    }
    public boolean a_piece_machine(){return this.nbPieceMachine>0;}

    public abstract Constantes.TypeJoueur get_type();
    public abstract Image get_image();
    public abstract String get_type_string();

}
