package dao;

import koneksi.KoneksiDatabase;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    private Connection conn;

    public UserDAO() {
        conn = KoneksiDatabase.getConnection();
    }

    public boolean login(String username, String password) {

        boolean status = false;

        try {

            String sql =
            "SELECT * FROM user WHERE username=? AND password=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return status;
    }
}