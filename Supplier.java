import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Supplier extends JFrame {

    Supplier() {

        setTitle("Data Supplier");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // =========================
        // BACKGROUND
        // =========================
        getContentPane().setBackground(Color.BLACK);

        setLayout(null);

        // =========================
        // TITLE
        // =========================
        JLabel title = new JLabel("DATA SUPPLIER");

        title.setForeground(new Color(212,175,55));

        title.setFont(new Font("Serif", Font.BOLD, 34));

        title.setBounds(60,40,400,50);

        add(title);

        // =========================
        // LABEL NAMA SUPPLIER
        // =========================
        JLabel lblNama = new JLabel("Nama Supplier");

        lblNama.setForeground(Color.WHITE);

        lblNama.setFont(new Font("Arial", Font.BOLD, 18));

        lblNama.setBounds(60,140,180,30);

        add(lblNama);

        // INPUT NAMA
        JTextField txtNama = new JTextField();

        txtNama.setBounds(250,140,260,40);

        txtNama.setFont(new Font("Arial", Font.PLAIN, 16));

        txtNama.setBackground(new Color(30,30,30));

        txtNama.setForeground(Color.WHITE);

        txtNama.setCaretColor(Color.WHITE);

        txtNama.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55), 2
                )
        );

        add(txtNama);

        // =========================
        // LABEL ALAMAT
        // =========================
        JLabel lblAlamat = new JLabel("Alamat");

        lblAlamat.setForeground(Color.WHITE);

        lblAlamat.setFont(new Font("Arial", Font.BOLD, 18));

        lblAlamat.setBounds(60,220,180,30);

        add(lblAlamat);

        // INPUT ALAMAT
        JTextField txtAlamat = new JTextField();

        txtAlamat.setBounds(250,220,260,40);

        txtAlamat.setFont(new Font("Arial", Font.PLAIN, 16));

        txtAlamat.setBackground(new Color(30,30,30));

        txtAlamat.setForeground(Color.WHITE);

        txtAlamat.setCaretColor(Color.WHITE);

        txtAlamat.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55), 2
                )
        );

        add(txtAlamat);

        // =========================
        // LABEL NO HP
        // =========================
        JLabel lblHp = new JLabel("No HP");

        lblHp.setForeground(Color.WHITE);

        lblHp.setFont(new Font("Arial", Font.BOLD, 18));

        lblHp.setBounds(60,300,180,30);

        add(lblHp);

        // INPUT HP
        JTextField txtHp = new JTextField();

        txtHp.setBounds(250,300,260,40);

        txtHp.setFont(new Font("Arial", Font.PLAIN, 16));

        txtHp.setBackground(new Color(30,30,30));

        txtHp.setForeground(Color.WHITE);

        txtHp.setCaretColor(Color.WHITE);

        txtHp.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55), 2
                )
        );

        add(txtHp);

        // =========================
        // BUTTON SIMPAN
        // =========================
        JButton btnSimpan = new JButton("Simpan");

        btnSimpan.setBounds(250,400,120,45);

        btnSimpan.setBackground(new Color(212,175,55));

        btnSimpan.setForeground(Color.BLACK);

        btnSimpan.setFont(new Font("Arial", Font.BOLD, 16));

        btnSimpan.setFocusPainted(false);

        add(btnSimpan);

        // =========================
        // BUTTON KEMBALI
        // =========================
        JButton btnKembali = new JButton("Kembali");

        btnKembali.setBounds(390,400,120,45);

        btnKembali.setBackground(Color.WHITE);

        btnKembali.setForeground(Color.BLACK);

        btnKembali.setFont(new Font("Arial", Font.BOLD, 16));

        btnKembali.setFocusPainted(false);

        add(btnKembali);

        // =========================
        // KOLOM TABEL
        // =========================
        String[] kolom = {
                "Nama Supplier",
                "Alamat",
                "No HP"
        };

        // MODEL
        DefaultTableModel model =
                new DefaultTableModel(kolom, 0);

        // TABLE
        JTable table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.setRowHeight(25);

        table.setBackground(new Color(30,30,30));

        table.setForeground(Color.WHITE);

        table.setGridColor(new Color(212,175,55));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(
                new Color(212,175,55)
        );

        table.getTableHeader().setForeground(Color.BLACK);

        // SCROLL
        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBounds(620,140,500,300);

        add(scroll);

        // =========================
        // EVENT SIMPAN
        // =========================
        btnSimpan.addActionListener(e -> {

            String nama = txtNama.getText();

            String alamat = txtAlamat.getText();

            String hp = txtHp.getText();

            model.addRow(new Object[]{

                    nama,
                    alamat,
                    hp

            });

            // RESET INPUT
            txtNama.setText("");

            txtAlamat.setText("");

            txtHp.setText("");

        });

        // =========================
        // EVENT KEMBALI
        // =========================
        btnKembali.addActionListener(e -> {

            new Dashboard();

            dispose();

        });

        // =========================
        // TAMPILKAN
        // =========================
        setVisible(true);
    }
}