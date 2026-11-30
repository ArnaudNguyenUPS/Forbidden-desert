import java.awt.Image;

public class OeilTempete extends Zone {
    
    public OeilTempete(int x, int y, int t){
        super(x, y, t);
    }

    public Image get_image(){
        return Constantes.imageOeil;
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.OEIL;
    }

    public boolean est_accessible(){
        return false;
    }
}
