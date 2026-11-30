import java.awt.Image;

public class Tunnel extends Zone{

    public Tunnel(int x, int y, int t){
        super(x, y, t);
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.TUNNEL;
    }

    public boolean est_accessible(){
        if(this.get_tonne_sable()<2){
            return true;
        }
        return false;
    }

    public Image get_image(){
        if(!get_explore()){
            return Constantes.imageInexplore;
        }
        return Constantes.imageTunnel;
    }

    @Override
    public boolean explore_tunnel(){return true;}
    
}
