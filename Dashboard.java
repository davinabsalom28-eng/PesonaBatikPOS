import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

public Dashboard() {
        // =========================
        // FRAME
        // =========================
        setTitle("Pesona Batik Dashboard");

        setSize(1400,900);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(
                new Color(20,20,20));

        setLayout(null);

        setResizable(false);

        // =========================
        // SIDEBAR
        // =========================
        JPanel sidebar = new JPanel();

        sidebar.setBounds(0,0,240,900);

        sidebar.setBackground(
                new Color(35,35,35));

        sidebar.setLayout(null);

        add(sidebar);

        // =========================
        // LOGO
        // =========================
        JLabel logo =
                new JLabel("👔 Pesona Batik");

        logo.setForeground(
                new Color(212,175,55));

        logo.setFont(
                new Font("Serif",
                        Font.BOLD,30));

        logo.setBounds(25,40,250,40);

        sidebar.add(logo);

        JLabel sub =
                new JLabel("Premium Fashion System");

        sub.setForeground(Color.WHITE);

        sub.setFont(
                new Font("Arial",
                        Font.PLAIN,13));

        sub.setBounds(30,78,200,20);

        sidebar.add(sub);

        // =========================
        // BUTTON MENU
        // =========================
        JButton btnData =
                createMenuButton(
                        "📦 Data Batik",
                        150);

        JButton btnCustomer =
                createMenuButton(
                        "👤 Customer",
                        215);

        JButton btnSupplier =
                createMenuButton(
                        "🚚 Supplier",
                        280);

        JButton btnTransaksi =
                createMenuButton(
                        "🛒 Transaksi",
                        345);

        JButton btnLaporan =
                createMenuButton(
                        "📊 Laporan",
                        410);

        JButton btnLogout =
                createMenuButton(
                        "⏻ Logout",
                        560);

        sidebar.add(btnData);
        sidebar.add(btnCustomer);
        sidebar.add(btnSupplier);
        sidebar.add(btnTransaksi);
        sidebar.add(btnLaporan);
        sidebar.add(btnLogout);

        // =========================
        // TITLE
        // =========================
        JLabel title =
                new JLabel("Dashboard");

        title.setForeground(
                new Color(212,175,55));

        title.setFont(
                new Font("Serif",
                        Font.BOLD,50));

        title.setBounds(300,40,500,60);

        add(title);

        JLabel welcome =
                new JLabel("Welcome back, Admin 👋");

        welcome.setForeground(Color.WHITE);

        welcome.setFont(
                new Font("Arial",
                        Font.PLAIN,18));

        welcome.setBounds(305,95,300,25);

        add(welcome);

        // =========================
        // CARD MENU
        // =========================
        JPanel cardBatik =
                createCard(
                        "👔",
                        "Data Batik",
                        "Kelola data batik",
                        300,170);

        JPanel cardCustomer =
                createCard(
                        "👤",
                        "Customer",
                        "Kelola data customer",
                        590,170);

        JPanel cardSupplier =
                createCard(
                        "🚚",
                        "Supplier",
                        "Kelola supplier",
                        880,170);

        JPanel cardTransaksi =
                createCard(
                        "🛒",
                        "Transaksi",
                        "Kelola transaksi",
                        300,390);

        JPanel cardLaporan =
                createCard(
                        "📊",
                        "Laporan",
                        "Lihat laporan",
                        590,390);

        add(cardBatik);
        add(cardCustomer);
        add(cardSupplier);
        add(cardTransaksi);
        add(cardLaporan);

        // =========================
        // CURSOR
        // =========================
        cardBatik.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cardCustomer.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cardSupplier.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cardTransaksi.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cardLaporan.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // =========================
        // EVENT CARD
        // =========================
        cardBatik.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                new DataBatik();

                dispose();
            }
        });

        cardCustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                new Customer();

                dispose();
            }
        });

        cardSupplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                new Supplier();

                dispose();
            }
        });

        cardTransaksi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                new Transaksi();

                dispose();
            }
        });

        cardLaporan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                new Laporan();

                dispose();
            }
        });

        // =========================
        // FOOTER
        // =========================
        JPanel footer = new JPanel();

        footer.setBounds(300,610,870,100);

        footer.setBackground(
                new Color(35,35,35));

        footer.setLayout(null);

        footer.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),1));

        add(footer);

        JLabel footerTitle =
                new JLabel("Pesonabatik 88 Dashboard");

        footerTitle.setForeground(
                new Color(212,175,55));

        footerTitle.setFont(
                new Font("Serif",
                        Font.BOLD,26));

        footerTitle.setBounds(30,20,400,30);

        footer.add(footerTitle);

        JLabel footerText =
                new JLabel(
                        "Distributor Batik Cotton Solo, Viscose, Korpri Dengan Kualitas Premium.");

        footerText.setForeground(Color.WHITE);

        footerText.setFont(
                new Font("Arial",
                        Font.PLAIN,15));

        footerText.setBounds(30,60,500,20);

        footer.add(footerText);

        // =========================
        // BUTTON EVENT
        // =========================
        btnData.addActionListener(e -> {

            new DataBatik();

            dispose();

        });

        btnCustomer.addActionListener(e -> {

            new Customer();

            dispose();

        });

        btnSupplier.addActionListener(e -> {

            new Supplier();

            dispose();

        });

        btnTransaksi.addActionListener(e -> {

            new Transaksi();

            dispose();

        });

        btnLaporan.addActionListener(e -> {

            new Laporan();

            dispose();

        });

        btnLogout.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Logout Berhasil!");

            System.exit(0);

        });

        setVisible(true);
    }

    // =========================
    // BUTTON MENU
    // =========================
    JButton createMenuButton(
            String text,
            int y) {

        JButton btn =
                new JButton(text);

        btn.setBounds(25,y,185,45);

        btn.setBackground(
                new Color(55,55,55));

        btn.setForeground(Color.WHITE);

        btn.setFont(
                new Font("Arial",
                        Font.BOLD,15));

        btn.setFocusPainted(false);

        btn.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),1));

        return btn;
    }

    // =========================
    // CARD
    // =========================
    JPanel createCard(
            String emoji,
            String title,
            String desc,
            int x,
            int y) {

        JPanel card =
                new JPanel();

        card.setBounds(x,y,240,180);

        card.setBackground(
                new Color(40,40,40));

        card.setLayout(null);

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(212,175,55),1));

        JLabel icon =
                new JLabel(emoji);

        icon.setFont(
                new Font("Segoe UI Emoji",
                        Font.PLAIN,40));

        icon.setBounds(25,20,60,50);

        card.add(icon);

        JLabel lblTitle =
                new JLabel(title);

        lblTitle.setForeground(
                new Color(212,175,55));

        lblTitle.setFont(
                new Font("Serif",
                        Font.BOLD,22));

        lblTitle.setBounds(25,85,200,30);

        card.add(lblTitle);

        JLabel lblDesc =
                new JLabel(desc);

        lblDesc.setForeground(Color.WHITE);

        lblDesc.setFont(
                new Font("Arial",
                        Font.PLAIN,14));

        lblDesc.setBounds(25,120,200,20);

        card.add(lblDesc);

        return card;
    }

    // =========================
    // MAIN
    // =========================
    public static void main(String[] args) {

        new Dashboard();

    }
}