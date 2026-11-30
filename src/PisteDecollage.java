import java.awt.Image;

public class PisteDecollage extends Zone{
    int nbPieces;

     public PisteDecollage(int x, int y, int t){
        super(x,y,t);
        nbPieces = 0;
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.PISTE;
    }

    public Image get_image(){
        if(!get_explore()){
            return Constantes.imageInexplore;
        }
        else{
            return Constantes.imagePisteDecollage;
        }
    }

    public boolean est_accessible(){
        if(this.get_tonne_sable()<2){
            return true;
        }
        return false;
    }

    @Override
    public int get_nbPieces(){return this.nbPieces;}

    @Override
    public void assemble_piece(PieceMachine piece){
        this.nbPieces++;
    }
}
