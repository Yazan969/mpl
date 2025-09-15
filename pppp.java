import javax.swing.JOptionPane;

public class pppp {

        public static void main(String[] args) {

                String nama, umurr, tinggii, statuss;

                nama = JOptionPane.showInputDialog(null,
                                "Nama:",
                                "Biodata - Nama",
                                JOptionPane.QUESTION_MESSAGE);

                umurr = JOptionPane.showInputDialog(null,
                                "Umur:",
                                "Biodata - Umur",
                                JOptionPane.QUESTION_MESSAGE);
                int umur = Integer.parseInt(umurr);

                tinggii = JOptionPane.showInputDialog(null,
                                "Tinggi:",
                                "Biodata - Tinggi",
                                JOptionPane.QUESTION_MESSAGE);
                double tinggi = Double.parseDouble(tinggii);

                statuss = JOptionPane.showInputDialog(null,
                                "Status:",
                                "Biodta - Status",
                                JOptionPane.QUESTION_MESSAGE);
                                boolean status = Boolean.parseBoolean(statuss);

                String hasil =  "===Output===\n\n"
                                + "nama : " + nama + "\n"
                                + "umur : " + umur + "\n"
                                + "tinggi : " + tinggi + "\n"
                                + "Status : " + status;

                JOptionPane.showMessageDialog(null,
                                hasil,
                                "Biodata",
                                JOptionPane.INFORMATION_MESSAGE);
        }
}
