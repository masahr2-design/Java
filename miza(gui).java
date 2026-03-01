import javax.swing.*;
import java.awt.*;

public class MizaGUI extends JFrame {

    private MizaTableModel model;
    private JTable tabela;

    private JTextField txtMaterial = new JTextField(10);
    private JTextField txtNoge = new JTextField(5);
    private JCheckBox chkZasedena = new JCheckBox("Zasedena");

    public MizaGUI() {
        setTitle("Seznam miz");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // model + tabela
        model = new MizaTableModel();
        tabela = new JTable(model);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // vnosni panel
        JPanel panel = new JPanel();
        panel.add(new JLabel("Material:"));
        panel.add(txtMaterial);
        panel.add(new JLabel("Noge:"));
        panel.add(txtNoge);
        panel.add(chkZasedena);

        JButton btnDodaj = new JButton("Dodaj");
        btnDodaj.addActionListener(e -> dodajMizo());
        panel.add(btnDodaj);

        add(panel, BorderLayout.NORTH);
    }

    private void dodajMizo() {
        try {
            String material = txtMaterial.getText();
            int noge = Integer.parseInt(txtNoge.getText());
            boolean zasedena = chkZasedena.isSelected();

            Miza m = new Miza(material, noge, zasedena);
            model.dodajMizo(m);

            txtMaterial.setText("");
            txtNoge.setText("");
            chkZasedena.setSelected(false);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Napaka: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MizaGUI().setVisible(true));
    }
}