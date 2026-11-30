import java.awt.Image;

public class ZoneQuelconque extends Zone{
    public ZoneQuelconque(int x, int y, int t){
        super(x,y,t);
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.QUELCONQUE;
    }

    public Image get_image(){
        if(!get_explore()){
            return Constantes.imageInexplore;
        }
        else{
            return Constantes.imageZoneQuelconque;
        }
    }

    public boolean est_accessible(){
        if(this.get_tonne_sable()<2){
            return true;
        }
        return false;
    }
}
