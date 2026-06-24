package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDatabase {

    private static Connection koneksi;

    public static Connection getConnection() {

        if (koneksi == null) {

            try {

                String url = "jdbc:mysql://localhost:3306/db_counterhp_231011402568";
                String user = "root";
                String password = "";

                DriverManager.registerDriver(
                    new com.mysql.cj.jdbc.Driver()
                );

                koneksi = DriverManager.getConnection(
                        url,
                        user,
                        password
                );

                System.out.println("Koneksi Berhasil");

            } catch (SQLException e) {

                System.out.println("Koneksi Gagal");
                System.out.println(e.getMessage());

            }

        }

        return koneksi;
    }
}