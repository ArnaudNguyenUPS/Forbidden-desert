import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Constantes {

    //Taille du desert
    public final static int tailleGrille = 5;

    //Taille des cases pour VueDesert, en pixels
    public final static int tailleCase = 160; 

    //Images qu'on utilise pour illustrer nos zones
    public final static Image imageZoneQuelconque = new ImageIcon("images/ZoneQuelconque2.png").getImage();
    public final static Image imageInexplore = new ImageIcon("images/Inexplore.png").getImage();
    public final static Image imageOeil = new ImageIcon("images/Oeil2.png").getImage();
    public final static Image imageOasis = new ImageIcon("images/Oasis.png").getImage();
    public final static Image imageCrash = new ImageIcon("images/Crash2.png").getImage();
    public final static Image imageTunnel = new ImageIcon("images/tunnel.png").getImage();
    public final static Image imagePisteDecollage = new ImageIcon("images/PisteDecollage.png").getImage();
    public final static Image imageBlanche = creerImageBlanche();
    public final static Image imageHelice = new ImageIcon("images/Helice.png").getImage();
    public final static Image imageHeliceColonne = new ImageIcon("images/HeliceColonne.png").getImage();
    public final static Image imageHeliceLigne = new ImageIcon("images/HeliceLigne.png").getImage();
    public final static Image imageBoussole = new ImageIcon("images/Boussole.png").getImage();
    public final static Image imageBoussoleColonne = new ImageIcon("images/BoussoleColonne.png").getImage();
    public final static Image imageBoussoleLigne = new ImageIcon("images/BoussoleLigne.png").getImage();
    public final static Image imageCrystal = new ImageIcon("images/Crystal.png").getImage();
    public final static Image imageCrystalColonne = new ImageIcon("images/CrystalColonne.png").getImage();
    public final static Image imageCrystalLigne = new ImageIcon("images/CrystalLigne.png").getImage();
    public final static Image imageMoteur = new ImageIcon("images/Moteur.png").getImage();
    public final static Image imageMoteurColonne = new ImageIcon("images/MoteurColonne.png").getImage();
    public final static Image imageMoteurLigne = new ImageIcon("images/MoteurLigne.png").getImage();

    
    //images qu'on utilise pour illustrer nos joueurs
    public final static Image imageJoueurQuelconque = new ImageIcon("images/JoueurQuelconque.png").getImage();

    private static Image creerImageBlanche() {
        BufferedImage img = new BufferedImage(tailleCase, tailleCase, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, tailleCase, tailleCase);
        g2d.dispose();
        return img;
    }

    // Niveau de la tempête initial
    public final static int lvlTempeteInit = 2;

    // Nombre d'oasis 
    public final static int nbOasis = 3;

    //Nombre de tunnels
    public final static int nbTunnel = 3;

    // Nombre de zone de crash
    public final static int nbZoneCrash = 1;

    //Nombre de PieceMachine
    public final static int nbPieceMachine = 4;

    //Nombre de piste de décollage
    public final static int nbPisteDecollage = 1;

    //Nombre de pièces à réunir
    public final static int nbZoneIndice = 2*nbPieceMachine;

     //Type permettant de reconnaître le type de zone
    public enum TypeZone { OASIS, CRASH, QUELCONQUE, OEIL, PISTE, TUNNEL, INDICE}

    //Type permettant de reconnaitre le type de joueur
    public enum TypeJoueur {QUELC, ARCH, ALP, EXPL, MET, NAV, PORT}

    //Type permettant de reconnaitre la pièce
    public enum TypePiece {HEL,MOT,BOU,CRY}

    //Couleur sable pour le bouton creuser
    public static final Color sable = new Color(210, 180, 140);

    //Couleur pour déplacer les personnages
    public static final Color deplacer = new Color(70, 100, 140);

    //Couleur pour le fond de nos panels
    public final static Color fond = new Color(245, 222, 179);

    //Couleur pour bouton explorer
    public final static Color explorer = new Color(255, 165, 0);

    //Couleur pour le bouton ramasser
    public static final Color ramasser = new Color(100, 150, 100);

    //Couleur pour bouton explorer pour oasis
    public final static Color oasis = new Color(173, 216, 230);

    //Couleur pour bouton explorer pour tunnel
    public final static Color tunnel = new Color(170, 150, 130);

    //Couleur pour bouton assembler
    public static final Color assembler = new Color(255, 215, 0);

    //fonction qui renvoie la couleur associé à l'action
    public final static Color couleur_type(Zone zone){
        TypeZone type = zone.get_type();
        switch(type){
            case OASIS :
                if(zone.get_explore() && !zone.a_eau()){
                    return Constantes.explorer;
                } 
                return Constantes.oasis;
            case TUNNEL : 
                if(!zone.get_explore()){
                    return Constantes.explorer; 
                }
                return Constantes.tunnel;
            default : return Constantes.explorer;
        }
    }

    //Niveau de départ de l'eau pour les joueurs
    public static final int lvlEau = 5;
}


