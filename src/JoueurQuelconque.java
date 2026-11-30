import java.awt.Image;

public class JoueurQuelconque extends Joueur {
    public JoueurQuelconque(int x, int y){
        super(x,y);
    }

    public Constantes.TypeJoueur get_type(){ return Constantes.TypeJoueur.QUELC;}

    public Image get_image(){
        return Constantes.imageJoueurQuelconque;
    }

    public String get_type_string(){
        return "Quelconque";
    }
}
