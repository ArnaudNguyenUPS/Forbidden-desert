import java.awt.Image;

public class ZoneCrash extends Zone {
    public ZoneCrash(int x, int y, int t){
        super(x, y, t);
        this.explore();
    }

    public Image get_image(){
        return Constantes.imageCrash;
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.CRASH;
    }

    public boolean est_accessible(){
        if(this.get_tonne_sable()<2){
            return true;
        }
        return false;
    }
}
