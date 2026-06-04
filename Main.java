import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // koneksi database
        Koneksi.getKoneksi();

        // membuka login
        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new Login().setVisible(true);

            }
        });
    }
}