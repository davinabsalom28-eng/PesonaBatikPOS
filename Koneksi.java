import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {

    private static Connection koneksi;

    public static Connection getKoneksi() {

        try {

            String url = "jdbc:mysql://localhost:3306/aplikasi_java";
            String user = "root";
            String password = "";

            koneksi = DriverManager.getConnection(url, user, password);

            System.out.println("Koneksi berhasil");

        } catch (Exception e) {

            System.out.println("Koneksi gagal");
            System.out.println(e.getMessage());

        }

        return koneksi;
    }
}