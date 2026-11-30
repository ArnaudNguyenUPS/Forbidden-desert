import java.awt.Image;

public class Oasis extends Zone{
    private boolean mirage; 

    public Oasis(int x, int y, int t, boolean mirage){
        super(x, y, t);
        this.mirage = mirage;
    }

    public Constantes.TypeZone get_type(){
        return Constantes.TypeZone.OASIS;
    }

    public Image get_image(){
        if(this.mirage && this.get_explore()){
            return Constantes.imageZoneQuelconque;
        }
        return Constantes.imageOasis;
    }

    public boolean est_accessible(){
        if(this.get_tonne_sable()<2){
            return true;
        }
        return false;
    }

    @Override
    public boolean a_eau(){return !this.mirage;}
}
