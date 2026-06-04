import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataBatik extends JFrame {

    DataBatik() {

        setTitle("Data Batik");

        setSize(1400, 850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(10,10,10));

        setLayout(null);

        setResizable(false);

        // =========================
        // TITLE
        // =========================
        JLabel title = new JLabel("DATA BATIK");

        title.setForeground(new Color(212,175,55));

        title.setFont(new Font("Serif", Font.BOLD, 48));

        title.setBounds(50,40,500,60);

        add(title);

        // =========================
        // LABEL NAMA
        // =========================
        JLabel lblNama = new JLabel("Nama Batik");

        lblNama.setForeground(Color.WHITE);

        lblNama.setFont(new Font("Arial", Font.BOLD, 18));

        lblNama.setBounds(70,180,150,30);

        add(lblNama);

        JTextField txtNama = new JTextField();

        txtNama.setBounds(300,175,420,50);

        txtNama.setBackground(new Color(35,35,35));

        txtNama.setForeground(Color.WHITE);

        txtNama.setCaretColor(Color.WHITE);

        txtNama.setFont(new Font("Arial", Font.PLAIN,16));

        txtNama.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(txtNama);

        // =========================
        // LABEL HARGA
        // =========================
        JLabel lblHarga = new JLabel("Harga");

        lblHarga.setForeground(Color.WHITE);

        lblHarga.setFont(new Font("Arial", Font.BOLD, 18));

        lblHarga.setBounds(70,300,150,30);

        add(lblHarga);

        JTextField txtHarga = new JTextField();

        txtHarga.setBounds(300,295,420,50);

        txtHarga.setBackground(new Color(35,35,35));

        txtHarga.setForeground(Color.WHITE);

        txtHarga.setCaretColor(Color.WHITE);

        txtHarga.setFont(new Font("Arial", Font.PLAIN,16));

        txtHarga.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(txtHarga);

        // =========================
        // LABEL STOK
        // =========================
        JLabel lblStok = new JLabel("Stok");

        lblStok.setForeground(Color.WHITE);

        lblStok.setFont(new Font("Arial", Font.BOLD, 18));

        lblStok.setBounds(70,420,150,30);

        add(lblStok);

        JTextField txtStok = new JTextField();

        txtStok.setBounds(300,415,420,50);

        txtStok.setBackground(new Color(35,35,35));

        txtStok.setForeground(Color.WHITE);

        txtStok.setCaretColor(Color.WHITE);

        txtStok.setFont(new Font("Arial", Font.PLAIN,16));

        txtStok.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(txtStok);

        // =========================
        // BUTTON SIMPAN
        // =========================
        JButton btnSimpan = new JButton("Simpan");

        btnSimpan.setBounds(300,560,170,55);

        btnSimpan.setBackground(new Color(212,175,55));

        btnSimpan.setForeground(Color.BLACK);

        btnSimpan.setFont(new Font("Arial", Font.BOLD, 20));

        btnSimpan.setFocusPainted(false);

        add(btnSimpan);

        // =========================
        // BUTTON KEMBALI
        // =========================
        JButton btnKembali = new JButton("Kembali");

        btnKembali.setBounds(520,560,170,55);

        btnKembali.setBackground(Color.WHITE);

        btnKembali.setForeground(Color.BLACK);

        btnKembali.setFont(new Font("Arial", Font.BOLD, 20));

        btnKembali.setFocusPainted(false);

        add(btnKembali);

        // =========================
        // KOLOM TABLE
        // =========================
        String[] kolom = {

                "Nama Batik",
                "Kategori",
                "Ukuran",
                "Harga",
                "Stok"

        };

        DefaultTableModel model =
                new DefaultTableModel(kolom,0);

        // =========================
        // DATA BATIK
        // =========================
        String[][] produkBatik = {

                {"Batik Viscose", "Viscose", "S / M / L / XL / XXL", "Rp900.000", "Ready"},

                {"Batik Korpri", "Korpri", "S / M / L / XL / XXL", "Rp200.000", "Ready"},

                {"Batik Solo Black", "Premium", "S / M / L / XL / XXL", "Rp180.000", "Ready"},

                {"Batik Solo Navy", "Premium", "S / M / L / XL / XXL", "Rp180.000", "Ready"}

        };

        // =========================
        // MASUKKAN DATA
        // =========================
        for(String[] data : produkBatik){

            model.addRow(data);

        }

        // =========================
        // TABLE
        // =========================
        JTable table = new JTable(model);

        table.setFillsViewportHeight(true);

        table.setBackground(new Color(20,20,20));

        table.setForeground(Color.WHITE);

        table.setRowHeight(42);

        table.setFont(new Font("Arial", Font.PLAIN, 15));

        table.setGridColor(new Color(212,175,55));

        table.setShowGrid(true);

        table.setIntercellSpacing(new Dimension(1,1));

        table.setSelectionBackground(
                new Color(212,175,55)
        );

        table.setSelectionForeground(Color.BLACK);

        // =========================
        // HEADER TABLE
        // =========================
        table.getTableHeader().setBackground(
                new Color(212,175,55)
        );

        table.getTableHeader().setForeground(Color.BLACK);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD,16)
        );

        table.getTableHeader().setPreferredSize(
                new Dimension(0,45)
        );

        // =========================
        // UKURAN KOLOM
        // =========================
        table.getColumnModel().getColumn(0).setPreferredWidth(180);

        table.getColumnModel().getColumn(1).setPreferredWidth(120);

        table.getColumnModel().getColumn(2).setPreferredWidth(220);

        table.getColumnModel().getColumn(3).setPreferredWidth(120);

        table.getColumnModel().getColumn(4).setPreferredWidth(90);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // =========================
// SCROLL TABLE
// =========================
JScrollPane scroll = new JScrollPane(table);

scroll.setBounds(760,170,620,250);

scroll.getViewport().setBackground(
        new Color(20,20,20)
);

scroll.setBorder(
        BorderFactory.createLineBorder(
                new Color(212,175,55),2
        )
);

add(scroll);

        // =========================
        // PREVIEW FOTO
        // =========================
        JLabel fotoLabel = new JLabel();

        fotoLabel.setBounds(900,440,300,300);

        fotoLabel.setHorizontalAlignment(JLabel.CENTER);

        fotoLabel.setVerticalAlignment(JLabel.CENTER);

        fotoLabel.setBackground(new Color(20,20,20));

        fotoLabel.setOpaque(true);

        fotoLabel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(fotoLabel);

        // =========================
        // EVENT SIMPAN
        // =========================
        btnSimpan.addActionListener(e -> {

            model.addRow(new Object[]{

                    txtNama.getText(),
                    "Custom",
                    "S / M / L / XL / XXL",
                    txtHarga.getText(),
                    txtStok.getText()

            });

            txtNama.setText("");

            txtHarga.setText("");

            txtStok.setText("");

        });

        // =========================
        // EVENT KEMBALI
        // =========================
        btnKembali.addActionListener(e -> {

            new Dashboard();

            dispose();

        });

        // =========================
        // EVENT KLIK TABLE
        // =========================
        table.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                // AMBIL DATA
                String nama =
                        table.getValueAt(row,0).toString();

                String harga =
                        table.getValueAt(row,3).toString();

                String stok =
                        table.getValueAt(row,4).toString();

                // TAMPILKAN KE TEXTFIELD
                txtNama.setText(nama);

                txtHarga.setText(harga);

                txtStok.setText(stok);

                // FOTO
                String path = "";

                if(nama.equals("Batik Viscose")){

                    path = "Img/Batik Viscose Motif Bunga Luxury.jpeg";

                }

                else if(nama.equals("Batik Korpri")){

                    path = "Img/Batik Korpri Pria Wanita.jpeg";

                }

                else if(nama.equals("Batik Solo Black")){

                    path = "Img/Batik Solo Lengan Pendek Premium.jpeg";

                }

                else if(nama.equals("Batik Solo Navy")){

                    path = "Img/BatikSolopremium.jpeg";

                }

                ImageIcon image =
                        new ImageIcon(path);

                Image img = image.getImage().getScaledInstance(
                        300,
                        300,
                        Image.SCALE_SMOOTH
                );

                fotoLabel.setIcon(
                        new ImageIcon(img)
                );
            }
        });

        setVisible(true);
    }
}