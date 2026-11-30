import java.awt.Image;

public class PieceMachine {
    private int x;
    private int y;
    private Constantes.TypePiece type;
    private boolean ramasser;


    public PieceMachine(int x, int y,Constantes.TypePiece type){
        this.x = x;
        this.y = y;
        this.type = type;
        this.ramasser = false;
    }

    public Constantes.TypePiece get_type(){return this.type;}
    
    public Image get_image(){
        switch(this.type){
            case HEL:
                return Constantes.imageHelice;
            case MOT:
                return Constantes.imageMoteur;
            case BOU:
                return Constantes.imageBoussole;
            case CRY:
                return Constantes.imageCrystal;
            default:
                return Constantes.imageBlanche;
        }
    }

    //Utile pour la fonction compare_zoneInd dans Desert.java, qui est utilie pour créer les pièces
    //Permet de créer deux tableaux de taille Constantes.nbPieceMachine tel que tab1[i] et tab2[i] ont la même piece
    public int get_indice_tab(){
        switch(this.type){
            case HEL:
                return 0;
            case MOT:
                return 1;
            case BOU:
                return 2;
            case CRY:
                return 3;
            default :
                return -1;
        }
    }

    public int get_x(){return this.x;}
    public int get_y(){return this.y;}

    public void set_coord(int x,int y){
        this.x = x;
        this.y = y;
    }

    public boolean get_ramasser(){return this.ramasser;}
    public void ramasse(){this.ramasser = true;}
}
