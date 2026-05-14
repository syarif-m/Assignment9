import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GUI extends JFrame {
    private JPanel mainPanel = new JPanel();

    private JTextField namaField = new JTextField(20);
    private JTextField tglLahirField = new JTextField(20);
    private JTextField noPendaftaranField = new JTextField(20);
    private JTextField noHpField = new JTextField(20);
    private JTextField emailField = new JTextField(20);
    private JTextArea alamatArea = new JTextArea(3, 20);
    private JButton submitButton = new JButton("Submit Pendaftaran");

    public GUI() {
        setTitle("Sistem Daftar Ulang Mahasiswa");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(null);

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(Color.WHITE);

        JLabel header = new JLabel("Form Daftar Ulang");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(header);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        mainPanel.add(buatBarisInput("Nama Lengkap", namaField));
        mainPanel.add(buatBarisInput("Tanggal Lahir", tglLahirField));
        mainPanel.add(buatBarisInput("No Pendaftaran", noPendaftaranField));
        mainPanel.add(buatBarisInput("No HP", noHpField));
        mainPanel.add(buatBarisInput("Email", emailField));
        
        alamatArea.setLineWrap(true);
        mainPanel.add(buatBarisInput("Alamat", new JScrollPane(alamatArea)));

        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.setBackground(new Color(22, 98, 1));
        submitButton.setForeground(Color.BLACK);
        submitButton.setFocusPainted(false);
        submitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(submitButton);

        add(mainPanel);
        tambahkanActionListener();
        setVisible(true);
    }

    private JPanel buatBarisInput(String labelText, Component inputComponent) {
        JPanel panelBaris = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBaris.setBackground(Color.WHITE);
        
        JLabel label = new JLabel(labelText + " :");
        label.setPreferredSize(new Dimension(130, 25));
        
        panelBaris.add(label);
        panelBaris.add(inputComponent);

        panelBaris.setMaximumSize(new Dimension(450, panelBaris.getPreferredSize().height));
        
        return panelBaris;
    }

    private void tambahkanActionListener() {
        submitButton.addActionListener(e -> {
            if (namaField.getText().isEmpty() || tglLahirField.getText().isEmpty() || 
                noPendaftaranField.getText().isEmpty() || noHpField.getText().isEmpty() || 
                alamatArea.getText().isEmpty() || emailField.getText().isEmpty()) {
                
                JOptionPane.showMessageDialog(this, "Peringatan: Semua data wajib diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            } else {
                int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin data yang Anda isi sudah benar?", "Konfirmasi Data", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    tampilkanHasil();
                }
            }
        });
    }

    private void tampilkanHasil() {
        JFrame resFrame = new JFrame("Hasil Pendaftaran");
        resFrame.setSize(400, 400);
        resFrame.setLocationRelativeTo(null);

        JTextArea resArea = new JTextArea();
        resArea.setEditable(false);
        resArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        resArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        String data = "--- DATA KONFIRMASI ---\n\n" +
                      "Nama           : " + namaField.getText() + "\n" +
                      "Tgl Lahir      : " + tglLahirField.getText() + "\n" +
                      "No Pendaftaran : " + noPendaftaranField.getText() + "\n" +
                      "No HP          : " + noHpField.getText() + "\n" +
                      "Email          : " + emailField.getText() + "\n" +
                      "Alamat         : " + alamatArea.getText();

        resArea.setText(data);
        resFrame.add(new JScrollPane(resArea));
        resFrame.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> new GUI());
    }
}