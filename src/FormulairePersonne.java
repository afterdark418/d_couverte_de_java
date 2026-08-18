import javax.swing.*;
import java.awt.*;
import java.sql.*;
public class FormulairePersonne extends JFrame {
    private JTextField champNom = new JTextField();
    private JTextField champPrenom = new JTextField();
    private JTextField champEmail = new JTextField();
    private JButton bouton = new JButton("Valider");
    public FormulairePersonne() {
        setTitle("S'enregistrer");
        setSize(400,250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2,5,5));
        add(new JLabel("Nom:"));
        add(champNom);
        add(new JLabel("Prénom:"));
        add(champPrenom);
        add(new JLabel("Email:"));
        add(champEmail);
        add(new JLabel(""));
        add(bouton);
        bouton.addActionListener(e -> enregistrer());
    }
    private void enregistrer() {
        String nom = champNom.getText();
        String prenom = champPrenom.getText();
        String email = champEmail.getText();
        String url = "jdbc:mysql://localhost:3306/premièrebd";
        String user = "root";
        String password = "";
        String sql = "INSERT INTO personne(nom,prenom,email) VALUES (?,?,?)";
        try(Connection connexion = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.setString(1,nom);
            stmt.setString(2,prenom);
            stmt.setString(3,email);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Personne enregistrée");
    } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur :" + ex.getMessage());
        }

        }
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new FormulairePersonne().setVisible(true));
    }
}
