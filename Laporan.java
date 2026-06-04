import javax.swing.*;
import java.awt.*;

public class Laporan extends JFrame {

    public Laporan() {

        // FRAME
        setTitle("Laporan");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // WARNA BACKGROUND
        getContentPane().setBackground(
                new Color(25, 25, 25));

        setLayout(null);

        // TITLE
        JLabel title = new JLabel("LAPORAN PENJUALAN");

        title.setForeground(
                new Color(212, 175, 55));

        title.setFont(
                new Font("Serif",
                        Font.BOLD, 32));

        title.setBounds(280, 30, 500, 40);

        add(title);

        // PANEL
        JPanel panel = new JPanel();

        panel.setBounds(50, 100, 880, 480);

        panel.setBackground(
                new Color(40, 40, 40));

        panel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212, 175, 55), 2));

        panel.setLayout(null);

        add(panel);

        // LABEL
        JLabel lbl = new JLabel("Data laporan akan tampil di sini");
                    panel.add(lbl);
                    
        lbl.setForeground(Color.WHITE);

        lbl.setFont(
                new Font("Arial",
                        Font.PLAIN, 20));

        lbl.setBounds(220, 200, 400, 30);

        panel.add(lbl);

        // BUTTON
        JButton btnKembali =
                new JButton("Kembali");

        btnKembali.setBounds(380, 570, 200, 40);
        btnKembali.setBackground(
                new Color(212, 175, 55));

        btnKembali.setForeground(Color.BLACK);

        btnKembali.setFont(
                new Font("Arial",
                        Font.BOLD, 16));

        add(btnKembali);

        btnKembali.addActionListener(e -> {

            new Dashboard();

            dispose();

        });

        setVisible(true);
    }

    public static void main(String[] args) {

        new Laporan();

    }
}