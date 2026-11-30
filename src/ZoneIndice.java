import java.awt.Image;

public class ZoneIndice extends Zone {
    PieceMachine piece;
    boolean ligne;
    boolean colonne;
    boolean zones_decouvertes;

    public ZoneIndice(int x,int y, int t, PieceMachine piece, boolean ligne,boolean colonne){
        super(x, y, t);
        this.piece = piece;
        this.ligne = ligne;
        this.colonne = colonne;
        this.zones_decouvertes = false;
    }

    public boolean est_accessible(){
        if(this.get_tonne_sable()<2){
            return true;
        }
        return false;
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.INDICE;
    }

    @Override
    public Constantes.TypePiece get_typePiece(){
        return this.piece.get_type();
    }

    @Override
    public boolean get_col(){return this.colonne;}

    @Override
    public boolean get_lig(){return this.ligne;}

    public Image get_image(){
        // if(this.zones_decouvertes){
        //     return Constantes.imageZoneQuelconque;
        // }
        if(this.get_explore()){
            switch(this.piece.get_type()){
                case BOU: 
                    if(this.ligne){
                        return Constantes.imageBoussoleLigne;
                    }
                    return Constantes.imageBoussoleColonne;
                case HEL:
                    if(this.ligne){
                        return Constantes.imageHeliceLigne;
                    }
                    return Constantes.imageHeliceColonne;
                case MOT:
                    if(this.ligne){
                        return Constantes.imageMoteurLigne;
                    }
                    return Constantes.imageMoteurColonne;
                case CRY:
                    if(this.ligne){
                        return Constantes.imageCrystalLigne;
                    }
                    return Constantes.imageCrystalColonne;
            }
        }
        return Constantes.imageInexplore;
    }

    @Override
    public PieceMachine get_piece(){return this.piece;}

    @Override
    public void zones_decouvertes(){this.zones_decouvertes=true;}

}
