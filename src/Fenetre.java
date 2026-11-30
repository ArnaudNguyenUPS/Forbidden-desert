import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class Fenetre extends JFrame {
    private VueDesert vue;
    private JButton finTourButton;
    private JButton creuseBouton;
    private JButton deplacerBouton;
    private JButton explorerBouton;
    private JButton donnerEauBouton;
    private JButton prendreEauBouton;
    private JButton ramasserBouton;
    private JButton boutonNord;
    private JButton boutonSud;
    private JButton boutonEst;
    private JButton boutonOuest;
    private JButton boutonMilieu;
    private JLabel lvlTempeteLabel;
    private JLabel totalSableLabel;
    private JLabel tourLabel;
    private JLabel nbActionLabel;
    private JLabel joueurActuelLabel;
    private JLabel roleJoueurLabel;
    private JPanel joueursPanel;
    private ArrayList<JLabel> eauLabels;
    private int tourActuel;
    private int nbActionTour;
    private boolean boutonCreuserActive;
    private boolean boutonDeplacerActive;
    private boolean boutonExplorerActive;
    private boolean boutonRamasserActive;
    private boolean boutonPrendreEauActive;
    private boolean boutonDonnerEauActive;
    private boolean assemblage;
    //private boolean boutonEmprunterActive;
    
    public Fenetre(VueDesert v){
        super("Le désert interdit");
        this.vue = v;
        this.tourActuel = 0;
        this.boutonCreuserActive = false;
        this.boutonDeplacerActive = true;
        this.boutonExplorerActive = false;
        this.boutonRamasserActive = false;
        this.boutonPrendreEauActive = false;
        this.boutonDonnerEauActive = false;
        this.assemblage = false;
        this.eauLabels = new ArrayList<>();
        setLayout(new BorderLayout());
        
        
        // Panneau de gauche pour les infos
        JPanel infoPanel = createInfoPanel();
        add(infoPanel, BorderLayout.WEST);
        
        // Vue du désert au centre
        add(this.vue, BorderLayout.CENTER);
        
        // Panneau horizontal à droite : boutons (gauche) + joueurs (droite)
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(800, 0)); // largeur ajustable
        
        JPanel controlPanel = createControlPanel();
        rightPanel.add(controlPanel, BorderLayout.WEST);
        
        this.joueursPanel = createJoueursPanel();
        rightPanel.add(this.joueursPanel, BorderLayout.EAST);
        
        add(rightPanel, BorderLayout.EAST);
        
        this.pack();
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        updateInfo();
        affiche_boutons_possible(get_joueur_actuel());
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(10, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setPreferredSize(new Dimension(200, 250));
        
        JLabel titleLabel = new JLabel("Informations");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);
        
        this.lvlTempeteLabel = new JLabel("Niveau tempete : " + this.vue.get_desert().get_lvlTempete());
        this.lvlTempeteLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(this.lvlTempeteLabel);
        
        this.totalSableLabel = new JLabel("Sable total : " + this.vue.get_desert().get_tonneSable() + " tonnes");
        this.totalSableLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(this.totalSableLabel);
        
        this.tourLabel = new JLabel("Tour : " + this.tourActuel);
        this.tourLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(this.tourLabel);

        this.joueurActuelLabel = new JLabel("Joueur : " + (this.get_num_joueur_actuel()+1));
        this.joueurActuelLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(this.joueurActuelLabel);
        
        this.roleJoueurLabel = new JLabel("Role :" +  this.get_joueur_actuel().get_type_string());
        this.roleJoueurLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(this.roleJoueurLabel);
        
        this.nbActionLabel = new JLabel("Action(s) restante(s) : " + (4-this.nbActionTour));
        this.nbActionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(this.nbActionLabel);

        panel.setBackground(Constantes.fond);

        return panel;
    }
    
    private JPanel createControlPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setPreferredSize(new Dimension(300, 450));
        mainPanel.setBackground(Constantes.fond);

        JPanel croixPanel = new JPanel();
        croixPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        croixPanel.setBackground(Constantes.fond);

        int boutonLargeur = 70;
        int boutonHauteur = 50;
        Dimension buttonSize = new Dimension(boutonLargeur, boutonHauteur);

        this.boutonNord = new JButton("N");
        this.boutonSud = new JButton("S");
        this.boutonEst = new JButton("E");
        this.boutonOuest = new JButton("O");
        this.boutonMilieu = new JButton("");

        this.boutonNord.setPreferredSize(buttonSize);
        this.boutonNord.setMinimumSize(buttonSize);
        this.boutonNord.setMaximumSize(buttonSize);

        this.boutonSud.setPreferredSize(buttonSize);
        this.boutonSud.setMinimumSize(buttonSize);
        this.boutonSud.setMaximumSize(buttonSize);

        this.boutonEst.setPreferredSize(buttonSize);
        this.boutonEst.setMinimumSize(buttonSize);
        this.boutonEst.setMaximumSize(buttonSize);

        this.boutonOuest.setPreferredSize(buttonSize);
        this.boutonOuest.setMinimumSize(buttonSize);
        this.boutonOuest.setMaximumSize(buttonSize);

        this.boutonMilieu.setPreferredSize(buttonSize);
        this.boutonMilieu.setMinimumSize(buttonSize);
        this.boutonMilieu.setMaximumSize(buttonSize);

        Font buttonFont = new Font("Arial", Font.BOLD, 18);
        this.boutonNord.setFont(buttonFont);
        this.boutonSud.setFont(buttonFont);
        this.boutonEst.setFont(buttonFont);
        this.boutonOuest.setFont(buttonFont);
        this.boutonMilieu.setFont(buttonFont);

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 1;
        gbc.gridy = 0;
        croixPanel.add(this.boutonNord, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        croixPanel.add(this.boutonOuest, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        croixPanel.add(this.boutonMilieu, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        croixPanel.add(this.boutonEst, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        croixPanel.add(this.boutonSud, gbc);

        JPanel wrapperPanel = new JPanel();
        wrapperPanel.setLayout(new GridBagLayout());
        wrapperPanel.add(croixPanel);
        wrapperPanel.setBackground(Constantes.fond);

        mainPanel.add(wrapperPanel, BorderLayout.CENTER);

        JPanel finTourPanel = new JPanel();
        finTourPanel.setLayout(new GridLayout(0, 1, 0, 5));
        finTourPanel.setBackground(Constantes.fond);

        this.deplacerBouton = new JButton("DEPLACER");
        this.deplacerBouton.setFont(new Font("Arial", Font.BOLD, 14));
        this.deplacerBouton.setPreferredSize(new Dimension(160, 45));
        this.deplacerBouton.setBackground(Constantes.deplacer);
        this.deplacerBouton.setForeground(Color.WHITE);
        finTourPanel.add(this.deplacerBouton);

        this.creuseBouton = new JButton("CREUSER");
        this.creuseBouton.setFont(new Font("Arial", Font.BOLD, 14));
        this.creuseBouton.setPreferredSize(new Dimension(160, 45));
        this.creuseBouton.setBackground(Constantes.sable);
        this.creuseBouton.setForeground(Color.BLACK);
        this.creuseBouton.setOpaque(true);
        this.creuseBouton.setBorderPainted(false);
        finTourPanel.add(this.creuseBouton);

        this.explorerBouton = new JButton("EXPLORER");
        this.explorerBouton.setFont(new Font("Arial", Font.BOLD, 14));
        this.explorerBouton.setPreferredSize(new Dimension(160, 45));
        this.explorerBouton.addActionListener(this::action_explorer);
        this.explorerBouton.setBackground(Constantes.explorer);
        this.explorerBouton.setForeground(Color.BLACK);
        this.explorerBouton.setOpaque(true);
        this.explorerBouton.setBorderPainted(false);
        finTourPanel.add(this.explorerBouton);

        JPanel eauPanel = new JPanel(new GridLayout(1, 2, 5, 0)); // 1 ligne, 2 colonnes
        eauPanel.setBackground(Constantes.fond);

        this.donnerEauBouton = new JButton("DONNER EAU");
        this.donnerEauBouton.setFont(new Font("Arial", Font.BOLD, 12));
        this.donnerEauBouton.setPreferredSize(new Dimension(80, 45));
        this.donnerEauBouton.setBackground(new Color(70, 130, 200));
        this.donnerEauBouton.setForeground(Color.WHITE);
        eauPanel.add(this.donnerEauBouton);

        this.prendreEauBouton = new JButton("PRENDRE EAU");
        this.prendreEauBouton.setFont(new Font("Arial", Font.BOLD, 12));
        this.prendreEauBouton.setPreferredSize(new Dimension(80, 45));
        this.prendreEauBouton.setBackground(new Color(70, 130, 200));
        this.prendreEauBouton.setForeground(Color.WHITE);
        eauPanel.add(this.prendreEauBouton);

        finTourPanel.add(eauPanel);

        this.ramasserBouton = new JButton("RAMASSER");
        this.ramasserBouton.setFont(new Font("Arial", Font.BOLD, 14));
        this.ramasserBouton.setPreferredSize(new Dimension(160, 45));
        this.ramasserBouton.setBackground(new Color(100, 150, 100));
        this.ramasserBouton.setForeground(Color.WHITE);
        this.ramasserBouton.setOpaque(true);
        this.ramasserBouton.setBorderPainted(false);
        finTourPanel.add(this.ramasserBouton);

        this.finTourButton = new JButton("FIN DE TOUR");
        this.finTourButton.setFont(new Font("Arial", Font.BOLD, 14));
        this.finTourButton.setPreferredSize(new Dimension(160, 45));
        this.finTourButton.addActionListener(this::actionFinTour);
        this.finTourButton.setBackground(new Color(180, 30, 30));
        this.finTourButton.setForeground(Color.WHITE);
        finTourPanel.add(this.finTourButton);

        mainPanel.add(finTourPanel, BorderLayout.SOUTH);

        this.boutonEst.addActionListener(this::action_est);
        this.boutonOuest.addActionListener(this::action_ouest);
        this.boutonNord.addActionListener(this::action_nord);
        this.boutonSud.addActionListener(this::action_sud);
        this.boutonMilieu.addActionListener(this::action_milieu);
        this.creuseBouton.addActionListener(this::action_creuser);
        this.deplacerBouton.addActionListener(this::action_deplacer);
        this.ramasserBouton.addActionListener(this::action_ramasser);
        //this.prendreEauBouton.addActionListener(this::);
        this.boutonMilieu.setEnabled(false);

        changer_couleur_croix(get_joueur_actuel());

        return mainPanel;
    }

    
    private JPanel createJoueursPanel() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    panel.setBackground(Constantes.fond);
    panel.setPreferredSize(new Dimension(500, 0)); // Plus large pour accueillir les pièces

    Joueur[] tab = this.vue.get_desert().get_tabJoueur();
    int nbJoueurs = this.vue.get_desert().get_nbJoueur();

    for (int i = 0; i < nbJoueurs; i++) {

        JPanel carte = new JPanel(new BorderLayout(10, 5));
        carte.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        carte.setBackground(Color.WHITE);
       
        carte.setMaximumSize(new Dimension(450, 160));
        carte.setAlignmentX(Component.CENTER_ALIGNMENT);

        Image img = tab[i].get_image();
        ImageIcon icon = new ImageIcon(img.getScaledInstance(150, 150, Image.SCALE_SMOOTH));
        JLabel imageLabel = new JLabel(icon);
        carte.add(imageLabel, BorderLayout.WEST);

        JPanel textePanel = new JPanel(new GridLayout(3, 1));
        textePanel.setBackground(Color.WHITE);
        JLabel numLabel = new JLabel("Joueur " + (i+1));
        numLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel roleLabel = new JLabel("Role : " + tab[i].get_type_string());
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        JLabel eauLabel = new JLabel("Eau : " + tab[i].get_lvlEau());
        eauLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        textePanel.add(numLabel);
        textePanel.add(roleLabel);
        textePanel.add(eauLabel);
        carte.add(textePanel, BorderLayout.CENTER);

        JPanel piecesPanel = new JPanel();
        piecesPanel.setLayout(new BoxLayout(piecesPanel, BoxLayout.Y_AXIS));
        piecesPanel.setBackground(new Color(240, 240, 240));
        piecesPanel.setBorder(BorderFactory.createTitledBorder("Pieces"));
        piecesPanel.setPreferredSize(new Dimension(100, 0));
        PieceMachine[] pieces = tab[i].get_tabPieceMachines();
        int nbPieces = tab[i].get_nbPieceMachine();
        for (int p = 0; p < nbPieces; p++) {
            if (pieces[p] != null) {
                JPanel pieceItem = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
                pieceItem.setBackground(new Color(240, 240, 240));
                
                Image pieceImg = pieces[p].get_image();
                ImageIcon pieceIcon = new ImageIcon(pieceImg.getScaledInstance(30, 30, Image.SCALE_SMOOTH));
                JLabel pieceImageLabel = new JLabel(pieceIcon);
                
                JLabel pieceNameLabel = new JLabel(getPieceName(pieces[p].get_type()));
                pieceNameLabel.setFont(new Font("Arial", Font.PLAIN, 10));
                
                pieceItem.add(pieceImageLabel);
                pieceItem.add(pieceNameLabel);
                piecesPanel.add(pieceItem);
            }
        }
        if (nbPieces == 0) {
            JLabel emptyLabel = new JLabel("Aucune piece");
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 10));
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            piecesPanel.add(emptyLabel);
        }
        
        carte.add(piecesPanel, BorderLayout.EAST);
        panel.add(carte);
        panel.add(Box.createVerticalStrut(10));

        this.eauLabels.add(eauLabel);
    }

    panel.setBackground(Constantes.fond);
    return panel;
    }

    private String getPieceName(Constantes.TypePiece type) {
        switch(type) {
            case HEL: return "Helice";
            case MOT: return "Moteur";
            case BOU: return "Boussole";
            case CRY: return "Crystal";
            default: return "";
        }
    }

    private void refreshJoueursPanel() {
        this.remove(this.joueursPanel);
        this.joueursPanel = createJoueursPanel();
        JPanel rightPanel = (JPanel) this.getContentPane().getComponent(2);
        rightPanel.remove(1);
        rightPanel.add(this.joueursPanel, BorderLayout.EAST);
        this.revalidate();
        this.repaint();
    }

    private void updateEauLabels() {
        Joueur[] tab = this.vue.get_desert().get_tabJoueur();
        for (int i = 0; i < tab.length && i < eauLabels.size(); i++) {
            int eau=0;
            if(tab[i].get_lvlEau()>0){
                eau = tab[i].get_lvlEau();
            }
            eauLabels.get(i).setText("Eau : " + eau);
        }
    }
    
    private void updateInfo() {
        lvlTempeteLabel.setText("Niveau tempete : " + vue.get_desert().get_lvlTempete());
        totalSableLabel.setText("Sable total : " + vue.get_desert().get_tonneSable() + " tonnes");
        tourLabel.setText("Tour : " + tourActuel);
        joueurActuelLabel.setText("Joueur : " + (get_num_joueur_actuel() + 1));
        roleJoueurLabel.setText("Role : " + get_joueur_actuel().get_type_string());
        nbActionLabel.setText("Action(s) restante(s) : " + (4 - this.nbActionTour));
        updateEauLabels(); // mise à jour des niveaux d'eau
    }
    
    private void actionFinTour(ActionEvent e) {
        finTour();
    }

    public void finTour(){
        if (this.vue.get_desert().a_perdu()) {
            finTourButton.setEnabled(false);
            boutonNord.setEnabled(false);
            boutonSud.setEnabled(false);
            boutonEst.setEnabled(false);
            boutonOuest.setEnabled(false);
            return;
        }
        tourActuel++;
        this.vue.get_desert().ajoute_tour();
        this.nbActionTour = 0;
        vue.get_desert().actionDesert();
        vue.repaint();
        updateInfo();
        updateEauLabels();
        if (vue.get_desert().a_perdu()) {
            vue.repaint();
        }
        affiche_boutons_possible(get_joueur_actuel());
    }
    
    public int getTourActuel() {
        return tourActuel;
    }

    public void action_sud(ActionEvent e){
        Joueur j = this.get_joueur_actuel();
        if(this.boutonDeplacerActive){
            j.deplace_sud();
        }
        else if(this.boutonCreuserActive){
            this.vue.get_desert().creuser(j.get_x()+1,j.get_y());
        }
        ajoute_action();
        affiche_boutons_possible(get_joueur_actuel());
        vue.repaint();
    }

    public void action_nord(ActionEvent e){
        Joueur j = this.get_joueur_actuel();
        if(this.boutonDeplacerActive){
            j.deplace_nord();
        }
        else if(this.boutonCreuserActive){
            this.vue.get_desert().creuser(j.get_x()-1,j.get_y());
        }
        ajoute_action();
        affiche_boutons_possible(get_joueur_actuel());
        this.vue.repaint();
    }

    public void action_ouest(ActionEvent e){
        Joueur j = this.get_joueur_actuel();
        if(this.boutonDeplacerActive){
            j.deplace_ouest();
        }
        else if(this.boutonCreuserActive){
            this.vue.get_desert().creuser(j.get_x(),j.get_y()-1);
        }
        else if(this.boutonExplorerActive && this.vue.get_emprunteTunnel()){
            this.vue.precedent_indTunnel();
            affiche_boutons_possible(get_joueur_actuel());
            vue.repaint();
            return;
        }
        ajoute_action();
        affiche_boutons_possible(get_joueur_actuel());
        this.vue.repaint();
    }

    public void action_est(ActionEvent e){
        Joueur j = this.get_joueur_actuel();
        if(this.boutonDeplacerActive){
            j.deplace_est();
        }
        else if(this.boutonCreuserActive){
            this.vue.get_desert().creuser(j.get_x(),j.get_y()+1);
        }
        else if(this.boutonExplorerActive && this.vue.get_emprunteTunnel()){
            this.vue.suivant_indTunnel();
            affiche_boutons_possible(get_joueur_actuel());
            vue.repaint();
            return;
        }
        ajoute_action();
        affiche_boutons_possible(get_joueur_actuel());
        vue.repaint();
    }

    public void action_milieu(ActionEvent e){
        Joueur j = this.get_joueur_actuel();
        int x_joueur = j.get_x();
        int y_joueur = j.get_y();
        if(this.assemblage){
            for(int i = 0; i < this.vue.get_desert().get_nbJoueur(); i++){
                Joueur joueur = this.vue.get_desert().get_tabJoueur()[i];
                PieceMachine[] pieces = joueur.get_tabPieceMachines();
                int nbPieces = joueur.get_nbPieceMachine();
                Zone piste = this.vue.get_desert().get_zone(x_joueur, y_joueur);
                for(int p = 0; p < nbPieces; p++){
                    if(pieces[p] != null){
                        piste.assemble_piece(pieces[p]);
                    }
                }
            }
            this.boutonMilieu.setEnabled(false);
            this.ramasserBouton.setEnabled(false);
            this.boutonRamasserActive = false;
            vue.repaint();
        }
        if(this.boutonCreuserActive){
            this.vue.get_desert().creuser(x_joueur,y_joueur);
        }
        if(this.boutonExplorerActive){
            Zone zone = this.vue.get_desert().get_zone(x_joueur, y_joueur);
            if(this.vue.get_emprunteTunnel()){
                joueur_teleporte(j, x_joueur, y_joueur);
                this.vue.set_emprunteTunnel(false);
                this.vue.reset_indTunnel();
            }
            else{
                if(zone.explore_tunnel() && zone.get_explore()){
                    this.vue.set_emprunteTunnel(true);
                    affiche_boutons_possible(get_joueur_actuel());
                    vue.repaint();
                    return;
                }
                zone.explore();
                if(zone.a_eau()){
                    Joueur[] tab = this.vue.get_desert().get_joueurs_zone(x_joueur, y_joueur).get_obj1();
                    int n = this.vue.get_desert().get_joueurs_zone(x_joueur, y_joueur).get_obj2();
                    for(int i = 0;i<n;i++){
                        tab[i].trouve_eau();
                    }
                }
                this.vue.get_desert().mettre_a_jour_pieces_visibles();
            }
        }
        if(this.boutonRamasserActive){
            Couple<PieceMachine[],Integer> couple = this.vue.get_desert().get_piece_zone(x_joueur, y_joueur);
            this.vue.get_desert().piece_ramasse(couple.get_obj1()[0]);
            refreshJoueursPanel();
        }

        ajoute_action();
        affiche_boutons_possible(get_joueur_actuel());
        vue.repaint();
    }

    private void joueur_teleporte(Joueur j, int x_actuel, int y_actuel){
        Zone zone = this.vue.get_desert().get_tunnel_accessible(x_actuel,y_actuel).get_obj1()[this.vue.get_indTunnel()];
        j.set_coord(zone.get_x(), zone.get_y());
    }

    private boolean verif_coord(int x, int y){
        if(x<0 || x>= Constantes.tailleGrille){
            return false;
        }
        else if(y<0 || y>=Constantes.tailleGrille){
            return false;
        }
        else{
            return true;
        }
    }

    public void affiche_boutons_possible(Joueur j){
        int x_joueur = j.get_x();
        int y_joueur = j.get_y();
        boolean sud = verif_coord(x_joueur+1, y_joueur);
        boolean nord = verif_coord(x_joueur-1, y_joueur);
        boolean ouest = verif_coord(x_joueur, y_joueur-1);
        boolean est = verif_coord(x_joueur, y_joueur+1);
        boolean zone_sud = false;
        boolean zone_nord = false;
        boolean zone_ouest = false;
        boolean zone_est = false;
        afficher_prendre_eau(j, x_joueur, y_joueur);
        affiche_bouton_creuser(j, x_joueur, y_joueur);
        afficher_bouton_explorer(x_joueur, y_joueur);
        afficher_bouton_ramasser(j,x_joueur, y_joueur);
        if(this.boutonCreuserActive){
            boolean zone_joueur = this.vue.get_desert().get_zone(x_joueur, y_joueur).a_du_sable();
            if(sud){
                zone_sud = this.vue.get_desert().get_zone(x_joueur + 1, y_joueur).a_du_sable();
            }
            if(nord){
                zone_nord = this.vue.get_desert().get_zone(x_joueur - 1, y_joueur).a_du_sable();
            }
            if(ouest){
                zone_ouest = this.vue.get_desert().get_zone(x_joueur, y_joueur - 1).a_du_sable();
            }
            if(est){
                zone_est = this.vue.get_desert().get_zone(x_joueur, y_joueur + 1).a_du_sable();
            }
            else{
                zone_est = false;
            }
            this.boutonMilieu.setEnabled(zone_joueur);
        }
        if(this.boutonExplorerActive){
            Zone zone_milieu = this.vue.get_desert().get_zone(x_joueur, y_joueur);
            boolean zone_joueur = !zone_milieu.get_explore(); 
            if(zone_milieu.explore_tunnel() && verifie_autre_tunnel(zone_milieu)){
                zone_joueur = true;
            }
            this.boutonMilieu.setEnabled(zone_joueur);
            if(this.vue.get_emprunteTunnel() && this.vue.get_desert().get_nb_tunnels_accessibles()>1){
                if(this.vue.get_indTunnel()==0){
                    zone_est = true;
                }
                else{
                    zone_ouest = true;
                }
            }
        }
        if(this.boutonDeplacerActive){
            if(sud){
                zone_sud = this.vue.get_desert().get_zone(x_joueur + 1, y_joueur).est_accessible();
            }
            if(nord){
                zone_nord = this.vue.get_desert().get_zone(x_joueur - 1, y_joueur).est_accessible();
            }
            if(ouest){
                zone_ouest = this.vue.get_desert().get_zone(x_joueur, y_joueur - 1).est_accessible();
            }
            if(est){
                zone_est = this.vue.get_desert().get_zone(x_joueur, y_joueur + 1).est_accessible();
            }
        }
        if(this.boutonRamasserActive){
            this.boutonMilieu.setEnabled(true);
        }
        this.boutonSud.setEnabled(zone_sud);
        this.boutonNord.setEnabled(zone_nord);
        this.boutonOuest.setEnabled(zone_ouest);
        this.boutonEst.setEnabled(zone_est);
        changer_couleur_croix(j);
        afficher_assembler();
        updateInfo();
    }

    public void afficher_assembler(){
        if(this.assemblage){
            this.finTourButton.setEnabled(false);
            this.boutonNord.setEnabled(false);
            this.boutonSud.setEnabled(false);
            this.boutonEst.setEnabled(false);
            this.boutonOuest.setEnabled(false);
            this.creuseBouton.setEnabled(false);
            this.deplacerBouton.setEnabled(false);
            this.explorerBouton.setEnabled(false);
            this.ramasserBouton.setEnabled(true);
            Color couleur = Constantes.assembler;
            this.boutonSud.setBackground(couleur);
            this.boutonNord.setBackground(couleur);
            this.boutonEst.setBackground(couleur);
            this.boutonOuest.setBackground(couleur);
            this.boutonMilieu.setBackground(couleur);
            this.boutonMilieu.setEnabled(true);
        }
    }

    private void affiche_bouton_creuser(Joueur j,int x_joueur, int y_joueur){
        boolean sud = verif_coord(x_joueur+1, y_joueur);
        boolean nord = verif_coord(x_joueur-1, y_joueur);
        boolean ouest = verif_coord(x_joueur, y_joueur-1);
        boolean est = verif_coord(x_joueur, y_joueur+1);
        boolean zone_sud = false;
        boolean zone_nord = false;
        boolean zone_ouest = false;
        boolean zone_est = false;
        boolean zone_joueur = this.vue.get_desert().get_zone(x_joueur, y_joueur).a_du_sable();
        if(sud){
            zone_sud = this.vue.get_desert().get_zone(x_joueur + 1, y_joueur).a_du_sable();
        }
        if(nord){
            zone_nord = this.vue.get_desert().get_zone(x_joueur - 1, y_joueur).a_du_sable();
        }
        if(ouest){
            zone_ouest = this.vue.get_desert().get_zone(x_joueur, y_joueur - 1).a_du_sable();
        }
        if(est){
            zone_est = this.vue.get_desert().get_zone(x_joueur, y_joueur + 1).a_du_sable();
        }
        boolean visible = ((zone_sud || zone_nord) || (zone_est || zone_ouest)) || zone_joueur;
        this.creuseBouton.setEnabled(visible);
    }

    private void afficher_bouton_explorer(int x_zone, int y_zone){
        this.explorerBouton.setText("EXPLORER");
        Zone zone = this.vue.get_desert().get_zone(x_zone,y_zone);
        if((zone.get_explore() || zone.a_du_sable()) && !zone.explore_tunnel()){
            this.explorerBouton.setEnabled(false);
            this.explorerBouton.setBackground(Constantes.explorer);
        }
        else{
            if(!zone.get_explore() || !zone.est_accessible()){
                this.explorerBouton.setEnabled(false);
                this.explorerBouton.setBackground(Constantes.explorer);
                return;
            }
            Color couleur = Constantes.couleur_type(zone);
            this.explorerBouton.setEnabled(true);
            this.explorerBouton.setBackground(couleur);
            if(zone.get_type() == Constantes.TypeZone.OASIS){
                this.explorerBouton.setText("BOIRE");
                
            }
            else if((zone.get_explore() && zone.est_accessible()) && zone.get_type() == Constantes.TypeZone.TUNNEL){
                this.explorerBouton.setText("EMPRUNTER");
                if(!verifie_autre_tunnel(zone)){
                    this.explorerBouton.setEnabled(false);
                }
            }
        }
    }

    public void afficher_prendre_eau(Joueur j,int x_joueur, int y_joueur){
        Couple<Joueur[],Integer> couple = this.vue.get_desert().get_joueurs_zone(x_joueur, y_joueur);
        Joueur[] tabJoueurs = couple.get_obj1();
        int nbJoueurs = couple.get_obj2();
        this.prendreEauBouton.setEnabled(true);
        if(nbJoueurs>1){
            for(int i=0;i<nbJoueurs;i++){
                Joueur j_tab = tabJoueurs[i];
                if(!(j_tab.get_x() == x_joueur && j_tab.get_y() == y_joueur) && j_tab.get_lvlEau()>1){
                    this.prendreEauBouton.setEnabled(true);
                    return;
                }
            }
            this.prendreEauBouton.setEnabled(false);
        }
        else{
            this.prendreEauBouton.setEnabled(false);
        }
    }

    public void afficher_bouton_ramasser(Joueur j,int x_joueur, int y_joueur){
        Couple<PieceMachine[],Integer> couple = this.vue.get_desert().get_piece_zone(x_joueur, y_joueur);
        int nb_pieces = couple.get_obj2();
        Zone zone =this.vue.get_desert().get_zone(x_joueur, y_joueur);
        boolean zone_libre = (!zone.a_du_sable() && zone.get_explore());
        this.ramasserBouton.setText("RAMASSER");
        this.ramasserBouton.setBackground(Constantes.ramasser);
        if(nb_pieces > 0 && zone_libre){
            this.ramasserBouton.setEnabled(true);
        }
        else if((zone.get_type()==Constantes.TypeZone.PISTE && zone_libre) && this.vue.get_desert().pret_a_assembler()){
            this.assemblage = true;
            this.ramasserBouton.setEnabled(true);
            this.ramasserBouton.setText("ASSEMBLER");
            this.ramasserBouton.setBackground(Constantes.assembler);
        }
        else{
            this.ramasserBouton.setEnabled(false);
        }
    }

    public boolean verifie_autre_tunnel(Zone zone){
        Couple<Zone[],Integer> couple = this.vue.get_desert().get_tab_type_zone(Constantes.TypeZone.TUNNEL);
        Zone[] tab = couple.get_obj1();
        int nbTunnels = couple.get_obj2();
        for(int i=0;i<nbTunnels;i++){
            if(!(zone.get_x()==tab[i].get_x() && zone.get_y()==tab[i].get_y()) && (tab[i].get_explore() && tab[i].est_accessible())){
                return true;
            }
        }
        return false;
    }

    private void changer_couleur_croix(Joueur j){
        Color couleur = get_couleur_croix(j);
        this.boutonSud.setBackground(couleur);
        this.boutonNord.setBackground(couleur);
        this.boutonEst.setBackground(couleur);
        this.boutonOuest.setBackground(couleur);
        this.boutonMilieu.setBackground(couleur);
    }
    
    private Color get_couleur_croix(Joueur j){
        if(this.boutonCreuserActive){
            changer_foreground_boutons(Color.BLACK);
            return Constantes.sable;
        }
        else if(this.boutonDeplacerActive){
             changer_foreground_boutons(Color.WHITE);
            return Constantes.deplacer;
        }
        else if(this.boutonExplorerActive){
            changer_foreground_boutons(Color.BLACK);
            Zone zone = this.vue.get_desert().get_zone(j.get_x(), j.get_y());
            return Constantes.couleur_type(zone);
        }
        else if(this.boutonRamasserActive){ 
            Zone zone = this.vue.get_desert().get_zone(j.get_x(), j.get_y());
            boolean zoneLibre = !(zone.get_explore() && zone.a_du_sable());
            boolean piste = zone.get_type() == Constantes.TypeZone.PISTE && j.a_piece_machine();
            if((zoneLibre && piste) && this.vue.get_desert().joueurs_reunis_piste()){
                changer_foreground_boutons(Color.BLACK);
                return Constantes.assembler;
            }
            changer_foreground_boutons(Color.WHITE);
            return Constantes.ramasser; 
        }
        return null;
    }

    public void changer_foreground_boutons(Color couleur){
        this.boutonNord.setForeground(couleur);
        this.boutonSud.setForeground(couleur);
        this.boutonEst.setForeground(couleur);
        this.boutonOuest.setForeground(couleur);
    }

    private Joueur get_joueur_actuel(){
        int nb_joueurs = this.vue.get_desert().get_nbJoueur();
        return this.vue.get_desert().get_tabJoueur()[this.tourActuel%nb_joueurs];
    }

    private int get_num_joueur_actuel(){
        return this.tourActuel%(this.vue.get_desert().get_nbJoueur());
    }

    public int get_nbActionTour(){
        return this.nbActionTour;
    }

    //La fin des tours est géré ici, pas très propre mais bon
    public void ajoute_action(){
        this.nbActionTour++;
        if(this.nbActionTour>=4){
            finTour();
            this.nbActionTour = 0;
        }
        updateInfo();
    }

    public void action_creuser(ActionEvent e){
        this.boutonCreuserActive = true;
        this.boutonDeplacerActive = false;
        this.boutonExplorerActive = false;
        this.boutonRamasserActive = false;
        this.boutonPrendreEauActive = false;
        this.boutonDonnerEauActive = false;
        this.vue.set_emprunteTunnel(false);
        Joueur j = get_joueur_actuel();
        affiche_boutons_possible(j);
        changer_couleur_croix(j);
        this.vue.repaint();
    } 

    public void action_deplacer(ActionEvent e){
        this.boutonCreuserActive = false;
        this.boutonDeplacerActive = true;
        this.boutonExplorerActive = false;
        this.boutonRamasserActive = false;
        this.boutonPrendreEauActive = false;
        this.boutonDonnerEauActive = false;
        this.vue.set_emprunteTunnel(false);
        this.boutonMilieu.setEnabled(false);
        Joueur j = get_joueur_actuel();
        affiche_boutons_possible(j);
        changer_couleur_croix(j);
        this.vue.repaint();
    }

    public void action_explorer(ActionEvent e){
        this.boutonCreuserActive = false;
        this.boutonDeplacerActive = false;
        this.boutonExplorerActive = true;
        this.boutonRamasserActive = false;
        this.boutonPrendreEauActive = false;
        this.boutonDonnerEauActive = false;
        this.vue.set_emprunteTunnel(false);
        Joueur j = get_joueur_actuel();
        affiche_boutons_possible(j);
        changer_couleur_croix(j);
        this.vue.repaint();
    }

    public void action_ramasser(ActionEvent e){
        this.boutonCreuserActive = false;
        this.boutonDeplacerActive = false;
        this.boutonExplorerActive = false;
        this.boutonRamasserActive = true;
        this.boutonPrendreEauActive = false;
        this.boutonDonnerEauActive = false;
        Joueur j = get_joueur_actuel();
        Zone zone = this.vue.get_desert().get_zone(j.get_x(), j.get_y());
        boolean zoneLibre = (!zone.a_du_sable() && zone.get_explore());
        if((zone.get_type() == Constantes.TypeZone.PISTE && zoneLibre) && this.vue.get_desert().pret_a_assembler()){
             this.creuseBouton.setEnabled(false);
            this.deplacerBouton.setEnabled(false);
            this.explorerBouton.setEnabled(false);
            this.finTourButton.setEnabled(false);
            this.boutonNord.setEnabled(false);
            this.boutonSud.setEnabled(false);
            this.boutonEst.setEnabled(false);
            this.boutonOuest.setEnabled(false);
            this.boutonMilieu.setEnabled(true);
        }  
        affiche_boutons_possible(j);
        changer_couleur_croix(j);
        this.vue.repaint();
    }


}