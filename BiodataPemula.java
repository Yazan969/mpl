import javax.swing.*;
import java.awt.event.*;

public class BiodataPemula extends JFrame {
    // Komponen
    JTextField txtNama, txtAlamat;
    JButton btnSimpan;

    public BiodataPemula() {
        setTitle("Form Biodata");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(null); 

        // Label dan TextField Nama
        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(20, 20, 80, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(100, 20, 150, 25);
        add(txtNama);

        // Label dan TextField Alamat
        JLabel lblAlamat = new JLabel("Alamat:");
        lblAlamat.setBounds(20, 60, 80, 25);
        add(lblAlamat);

        txtAlamat = new JTextField();
        txtAlamat.setBounds(100, 60, 150, 25);
        add(txtAlamat);

        // Tombol Simpan
        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(100, 100, 100, 30);
        add(btnSimpan);

        // Event Tombol
        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanBiodata();
            }
        });
    }

    // Method tampilkan hasil di popup
    private void tampilkanBiodata() {
        String nama = txtNama.getText();
        String alamat = txtAlamat.getText();

        JOptionPane.showMessageDialog(this,
                "=== Biodata ===\n" +
                "Nama: " + nama + "\n" +
                "Alamat: " + alamat,
                "Hasil Input",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        BiodataPemula form = new BiodataPemula();
        form.setVisible(true);
    }
}
