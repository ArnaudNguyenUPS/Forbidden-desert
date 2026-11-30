import javax.swing.*;
import java.awt.*;

public class VueDesert extends JPanel{
    private Desert desert;
    private boolean emprunteTunnel;
    private int indTunnel;
    
    public VueDesert(Desert desert) {
        this.desert = desert;
        this.emprunteTunnel = false;
        this.indTunnel = 0;
        setPreferredSize(new Dimension(
            Constantes.tailleGrille * Constantes.tailleCase, 
            Constantes.tailleGrille * Constantes.tailleCase
        ));
        setBackground(Constantes.fond);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < Constantes.tailleGrille; i++) {
            for (int j = 0; j < Constantes.tailleGrille; j++) {
                Zone zone = this.desert.get_zone(i, j);
                int x = j * Constantes.tailleCase;
                int y = i * Constantes.tailleCase;
                Image image = zone.get_image();
                g.drawImage(image, x, y, Constantes.tailleCase, Constantes.tailleCase, this);
                this.desert.mettre_a_jour_pieces_visibles();
                dessine_joueurs_pieces(g, i, j);
                g.setColor(Color.BLACK);
                g.drawRect(x, y, Constantes.tailleCase, Constantes.tailleCase);
                affiche_tonnage_sable(g,zone, x, y);
            }
        }
        if(this.emprunteTunnel){
            Joueur j = this.desert.get_joueur_actuel();
            int x_joueur = j.get_x();
            int y_joueur = j.get_y();
            choisir_tunnel(g, x_joueur, y_joueur);
        }
        if(this.desert.a_perdu()){
            afficher_message_perdu(g);
        }
        if(this.desert.a_gagne()){
            afficher_message_gagne(g);
        }
    }

    private void affiche_tonnage_sable(Graphics g, Zone zone, int x, int y){
        if (zone.get_tonne_sable() > 0) {
        String texte = String.valueOf(zone.get_tonne_sable());
        int rectWidth = 40;
        int rectHeight = 35;
        int rectX = x + Constantes.tailleCase - rectWidth - 5;
        int rectY = y + 5;
        g.setColor(new Color(180, 0, 0, 220));
        g.fillRect(rectX, rectY, rectWidth, rectHeight);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        FontMetrics fm = g.getFontMetrics();
        int textX = rectX + (rectWidth - fm.stringWidth(texte)) / 2;
        int textY = rectY + (rectHeight + fm.getAscent() - fm.getDescent()) / 2;
        g.drawString(texte, textX, textY);
        }
    }

    public Desert get_desert() {return this.desert;}

    public void afficher_message_perdu(Graphics g) {
        g.setColor(new Color(0, 0, 0, 127)); 
        g.fillRect(0, 0, Constantes.tailleCase * Constantes.tailleGrille, Constantes.tailleCase * Constantes.tailleGrille);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 72));  
        String message = "PERDU !";
        FontMetrics fm = g.getFontMetrics();
        int largeur_texte = fm.stringWidth(message);
        int hauteur_texte = fm.getHeight();
        int x = (Constantes.tailleCase * Constantes.tailleGrille - largeur_texte) / 2;
        int y = (Constantes.tailleCase * Constantes.tailleGrille) / 2 - hauteur_texte / 4;  
        g.setColor(Color.BLACK);
        g.drawString(message, x + 4, y + 4);
        g.setColor(Color.RED);
        g.drawString(message, x, y);
    }

    public void afficher_message_gagne(Graphics g) {
        g.setColor(new Color(0, 0, 0, 127)); 
        g.fillRect(0, 0, Constantes.tailleCase * Constantes.tailleGrille, Constantes.tailleCase * Constantes.tailleGrille);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 72));  
        String message = "GAGNE !";
        FontMetrics fm = g.getFontMetrics();
        int largeur_texte = fm.stringWidth(message);
        int hauteur_texte = fm.getHeight();
        int x = (Constantes.tailleCase * Constantes.tailleGrille - largeur_texte) / 2;
        int y = (Constantes.tailleCase * Constantes.tailleGrille) / 2 - hauteur_texte / 4;  
        g.setColor(Color.BLACK);
        g.drawString(message, x + 4, y + 4);
        g.setColor(Color.GREEN);
        g.drawString(message, x, y);
    }

    //Dessine les joueurs et pièces sur les cases
    public void dessine_joueurs_pieces(Graphics g, int x_zone, int y_zone){
        Couple<Joueur[],Integer> couple_joueur = this.desert.get_joueurs_zone(x_zone,y_zone);
        int nb_joueurs = couple_joueur.get_obj2();
        Joueur[] tab = couple_joueur.get_obj1();
        Couple<PieceMachine[],Integer> couple_piece = this.desert.get_piece_zone(x_zone, y_zone);
        int nb_pieces = couple_piece.get_obj2();
        PieceMachine[] tab_pieces = couple_piece.get_obj1();
        for(int i = 0; i < nb_joueurs + nb_pieces; i++){
            int x_pixels = x_zone * Constantes.tailleCase;
            int y_pixels = y_zone * Constantes.tailleCase;
            int largeur = Constantes.tailleCase / (nb_joueurs+nb_pieces);
            Image image;
            if(i<nb_joueurs) {
                image = tab[i].get_image();
            }
            else{
                if(tab_pieces[i-nb_joueurs].get_ramasser()){
                    image = null;
                }
                else{
                    image = tab_pieces[i-nb_joueurs].get_image();
                }
            }
            g.drawImage(image, y_pixels + i * largeur, x_pixels, largeur, Constantes.tailleCase, this);
        }
    }

    //Met contour blanc autour d'une case choisie
    //x et y sont les coordonnées en pixels
    public void contour_choix(Graphics g, int x, int y) {
        int epaisseur = (int)(0.1 * Constantes.tailleCase);
        g.setColor(Color.WHITE);
        g.fillRect(x, y, epaisseur, Constantes.tailleCase);
        g.fillRect(x + Constantes.tailleCase - epaisseur, y, epaisseur, Constantes.tailleCase);
        g.fillRect(x, y, Constantes.tailleCase, epaisseur);
        g.fillRect(x, y + Constantes.tailleCase - epaisseur, Constantes.tailleCase, epaisseur);
    }

    //met filtre noir sur toutes les cases sauf les tunnels accessibles hors tunnel actuel
    public void choisir_tunnel(Graphics g,int x_actuel,int y_actuel){
        g.setColor(new Color(0, 0, 0, 200)); 
        g.fillRect(0, 0, Constantes.tailleCase * Constantes.tailleGrille, Constantes.tailleCase * Constantes.tailleGrille);
        Couple<Zone[],Integer> couple = this.desert.get_tunnel_accessible(x_actuel, y_actuel);
        Zone[] tab_tunnels_accessibles = couple.get_obj1();
        int nb_tunnel = couple.get_obj2();
        for(int i=0;i<nb_tunnel;i++){
            int x = tab_tunnels_accessibles[i].get_x()*Constantes.tailleCase;
            int y = tab_tunnels_accessibles[i].get_y()*Constantes.tailleCase;
            g.drawImage(Constantes.imageTunnel, y, x, Constantes.tailleCase, Constantes.tailleCase, this);
            if(i==this.indTunnel){
                contour_choix(g, y, x);
            }
            dessine_joueurs_pieces(g, tab_tunnels_accessibles[i].get_x(), tab_tunnels_accessibles[i].get_y());
        }
    }

    public void dessine_piece_machine(Graphics g){
        
    }

    public void set_emprunteTunnel(boolean b){
        this.emprunteTunnel = b;
    }

    public int get_indTunnel(){return this.indTunnel;}
    public void suivant_indTunnel(){this.indTunnel++;}
    public void precedent_indTunnel(){this.indTunnel--;}
    public void reset_indTunnel(){this.indTunnel=0;}

    public boolean get_emprunteTunnel(){return this.emprunteTunnel;}
}