import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Transaksi extends JFrame {

    Transaksi() {

        setTitle("Transaksi Penjualan");

        setSize(1280,760);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.BLACK);

        setLayout(null);

        setResizable(false);

        // =========================
        // TITLE
        // =========================
        JLabel title =
                new JLabel("TRANSAKSI");

        title.setForeground(
                new Color(212,175,55));

        title.setFont(
                new Font("Serif",
                        Font.BOLD,50));

        title.setBounds(60,30,500,60);

        add(title);

        // =========================
        // LABEL NAMA
        // =========================
        JLabel lblNama =
                new JLabel("Nama Batik");

        lblNama.setForeground(Color.WHITE);

        lblNama.setFont(
                new Font("Arial",
                        Font.BOLD,18));

        lblNama.setBounds(60,140,180,30);

        add(lblNama);

        // =========================
        // COMBO BATIK
        // =========================
        String[] batik = {

                "Batik Viscose",
                "Batik Korpri",
                "Batik Solo Black",
                "Batik Solo Navy"

        };

        JComboBox<String> cmbBatik =
                new JComboBox<>(batik);

        cmbBatik.setBounds(250,140,430,50);

        cmbBatik.setBackground(Color.WHITE);

        cmbBatik.setForeground(Color.BLACK);

        cmbBatik.setFont(
                new Font("Arial",
                        Font.PLAIN,18));

        cmbBatik.setFocusable(false);

        cmbBatik.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        UIManager.put("ComboBox.selectionBackground",
                new Color(212,175,55));

        UIManager.put("ComboBox.selectionForeground",
                Color.BLACK);

        add(cmbBatik);

        // =========================
        // LABEL HARGA
        // =========================
        JLabel lblHarga =
                new JLabel("Harga");

        lblHarga.setForeground(Color.WHITE);

        lblHarga.setFont(
                new Font("Arial",
                        Font.BOLD,18));

        lblHarga.setBounds(60,230,180,30);

        add(lblHarga);

        JTextField txtHarga =
                new JTextField();

        txtHarga.setBounds(250,225,430,50);

        txtHarga.setEditable(false);

        txtHarga.setBackground(
                new Color(35,35,35));

        txtHarga.setForeground(
                new Color(212,175,55));

        txtHarga.setFont(
                new Font("Arial",
                        Font.BOLD,16));

        txtHarga.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(txtHarga);

        // =========================
        // LABEL JUMLAH
        // =========================
        JLabel lblJumlah =
                new JLabel("Jumlah");

        lblJumlah.setForeground(Color.WHITE);

        lblJumlah.setFont(
                new Font("Arial",
                        Font.BOLD,18));

        lblJumlah.setBounds(60,320,180,30);

        add(lblJumlah);

        JTextField txtJumlah =
                new JTextField();

        txtJumlah.setBounds(250,315,430,50);

        txtJumlah.setBackground(
                new Color(35,35,35));

        txtJumlah.setForeground(Color.WHITE);

        txtJumlah.setFont(
                new Font("Arial",
                        Font.PLAIN,16));

        txtJumlah.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(txtJumlah);

        // =========================
        // LABEL TOTAL
        // =========================
        JLabel lblTotal =
                new JLabel("Total");

        lblTotal.setForeground(Color.WHITE);

        lblTotal.setFont(
                new Font("Arial",
                        Font.BOLD,18));

        lblTotal.setBounds(60,410,180,30);

        add(lblTotal);

        JTextField txtTotal =
                new JTextField();

        txtTotal.setBounds(250,405,430,50);

        txtTotal.setEditable(false);

        txtTotal.setBackground(
                new Color(35,35,35));

        txtTotal.setForeground(
                new Color(212,175,55));

        txtTotal.setFont(
                new Font("Arial",
                        Font.BOLD,16));

        txtTotal.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2
                )
        );

        add(txtTotal);

        // =========================
        // DANA
        // =========================
        JLabel dana =
                new JLabel("Pembayaran DANA");

        dana.setForeground(
                new Color(212,175,55));

        dana.setFont(
                new Font("Arial",
                        Font.BOLD,18));

        dana.setBounds(60,470,300,30);

        add(dana);

        JLabel nomorDana =
                new JLabel("089652500537");

        nomorDana.setForeground(Color.WHITE);

        nomorDana.setFont(
                new Font("Arial",
                        Font.BOLD,26));

        nomorDana.setBounds(60,505,300,40);

        add(nomorDana);

        // =========================
        // BUTTON HITUNG
        // =========================
        JButton btnHitung =
                new JButton("Hitung");

        btnHitung.setBounds(250,590,180,45);

        btnHitung.setBackground(
                new Color(212,175,55));

        btnHitung.setForeground(Color.BLACK);

        btnHitung.setFont(
                new Font("Arial",
                        Font.BOLD,16));

        btnHitung.setFocusPainted(false);

        add(btnHitung);

        // =========================
        // BUTTON SIMPAN
        // =========================
        JButton btnSimpan =
                new JButton("Simpan");

        btnSimpan.setBounds(500,590,180,45);

        btnSimpan.setBackground(
                new Color(212,175,55));

        btnSimpan.setForeground(Color.BLACK);

        btnSimpan.setFont(
                new Font("Arial",
                        Font.BOLD,16));

        btnSimpan.setFocusPainted(false);

        add(btnSimpan);

        // =========================
        // BUTTON KEMBALI
        // =========================
        JButton btnKembali =
                new JButton("Kembali");

        btnKembali.setBounds(250,650,430,45);

        btnKembali.setBackground(Color.WHITE);

        btnKembali.setForeground(Color.BLACK);

        btnKembali.setFont(
                new Font("Arial",
                        Font.BOLD,16));

        btnKembali.setFocusPainted(false);

        add(btnKembali);

        // =========================
        // TABEL
        // =========================
        String[] kolom = {

                "Nama Batik",
                "Harga",
                "Jumlah",
                "Total"

        };

        DefaultTableModel model =
                new DefaultTableModel(kolom,0);

        JTable table =
                new JTable(model);

        table.setBackground(
                new Color(20,20,20));

        table.setForeground(Color.WHITE);

        table.setRowHeight(35);

        table.setGridColor(
                new Color(212,175,55));

        table.setFont(
                new Font("Arial",
                        Font.PLAIN,16));

        table.getTableHeader().setBackground(
                new Color(212,175,55));

        table.getTableHeader().setForeground(
                Color.BLACK);

        table.getTableHeader().setFont(
                new Font("Arial",
                        Font.BOLD,16));

        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBounds(760,140,480,560);

        scroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),2));

        add(scroll);

        // =========================
        // AUTO HARGA
        // =========================
        cmbBatik.addActionListener(e -> {

            String pilih =
                    cmbBatik.getSelectedItem().toString();

            if(pilih.equals("Batik Viscose")) {

                txtHarga.setText("900.000");

            } else if(pilih.equals("Batik Korpri")) {

                txtHarga.setText("200.000");

            } else if(pilih.equals("Batik Solo Black")) {

                txtHarga.setText("180.000");

            } else {

                txtHarga.setText("180.000");

            }

        });

        txtHarga.setText("900.000");

        // =========================
// HITUNG
// =========================
btnHitung.addActionListener(e -> {

    try {

        // HAPUS TITIK DARI HARGA
        String hargaText =
                txtHarga.getText().replace(".", "");

        int harga =
                Integer.parseInt(hargaText);

        int jumlah =
                Integer.parseInt(
                        txtJumlah.getText());

        int total =
                harga * jumlah;

        // FORMAT TOTAL
        String totalFormat =
                String.format("%,d", total)
                        .replace(",", ".");

        txtTotal.setText(
                "Rp " + totalFormat);

    }

    catch (Exception ex) {

        JOptionPane.showMessageDialog(
                null,
                "Input harus angka!");

    }

});

        // =========================
        // SIMPAN
        // =========================
       btnSimpan.addActionListener(e -> {

    model.addRow(new Object[]{

            cmbBatik.getSelectedItem(),
            txtHarga.getText(),
            txtJumlah.getText(),
            txtTotal.getText()

    });

    DataLaporan.data.add(new Object[]{

            cmbBatik.getSelectedItem(),
            txtHarga.getText(),
            txtJumlah.getText(),
            txtTotal.getText()

    });

    JOptionPane.showMessageDialog(
            null,
            "Transaksi berhasil disimpan!");

    txtJumlah.setText("");

    txtTotal.setText("");

});
           

        // =========================
        // KEMBALI
        // =========================
        btnKembali.addActionListener(e -> {

            new Dashboard();

            dispose();

        });

        setVisible(true);
    }

    // =========================
    // MAIN
    // =========================
    public static void main(String[] args) {

        new Transaksi();

    }
}