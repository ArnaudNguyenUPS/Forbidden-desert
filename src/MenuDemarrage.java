import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MenuDemarrage extends JFrame {
    
    private JComboBox<Integer> combo;

    public MenuDemarrage() {
        super("Le desert interdit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("Nombre de joueurs :", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        
        this.combo = new JComboBox<>(new Integer[]{2, 3, 4});
        this.combo.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JButton demarrer = new JButton("Demarrer");
        demarrer.setFont(new Font("Arial", Font.BOLD, 14));
        
        panel.add(label);
        panel.add(this.combo);
        panel.add(demarrer);
        
        add(panel);
        
        demarrer.addActionListener(this::action_demarrer);
        
        setVisible(true);
    }

    private void action_demarrer(ActionEvent e){
        int nbJoueurs = (int) combo.getSelectedItem();
            lancerPartie(nbJoueurs);
            dispose();
    }
    
    private void lancerPartie(int nbJoueurs) {
        Desert desert = new Desert(Constantes.lvlTempeteInit + 0.5, nbJoueurs);
        VueDesert vueDesert = new VueDesert(desert);
        new Fenetre(vueDesert);
    }
}