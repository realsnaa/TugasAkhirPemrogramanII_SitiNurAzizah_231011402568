package dao;

public class TestLogin {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        boolean hasil =
                dao.login("admin", "admin123");

        if (hasil) {

            System.out.println("Login Berhasil");

        } else {

            System.out.println("Login Gagal");

        }

    }
}