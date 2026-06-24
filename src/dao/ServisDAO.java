/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import koneksi.KoneksiDatabase;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Servis;

/**
 *
 * @author Azizah
 */
public class ServisDAO {
    
    private final Connection conn;
    
    public ServisDAO() {
        conn = KoneksiDatabase.getConnection();
    }
    
    public boolean simpanServis(Servis servis) {
        
        boolean berhasil = false;
        
    try {
        
        String sql = "INSERT INTO servis(kode_servis,nama_pelanggan,no_hp,keluhan,biaya,status) VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        
        ps.setString(1, servis.getKodeServis());
        ps.setString(2, servis.getNamaPelanggan());
        ps.setString(3, servis.getNoHp());
        ps.setString(4, servis.getKeluhan());
        ps.setDouble(5, servis.getBiaya());
        ps.setString(6, servis.getStatus());

        berhasil = ps.executeUpdate() > 0;
        
    } catch (SQLException e) {
        System.out.println(e.getMessage());
        }
    
        return berhasil;
    }
    
    public List<Servis> getAllServis() {

        List<Servis> list = new ArrayList<>();

        try {
            
            String sql = "SELECT * FROM servis";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                Servis servis = new Servis();

                servis.setIdServis(rs.getInt("id_servis"));
                servis.setKodeServis(rs.getString("kode_servis"));
                servis.setNamaPelanggan(rs.getString("nama_pelanggan"));
                servis.setNoHp(rs.getString("no_hp"));
                servis.setKeluhan(rs.getString("keluhan"));
                servis.setBiaya(rs.getDouble("biaya"));
                servis.setStatus(rs.getString("status"));

                list.add(servis);
            }
        
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        
        return list;
    }

    public List<Servis> getServisByStatus(String status) {

        List<Servis> list = new ArrayList<>();

        try {
            
            String sql = "SELECT * FROM servis WHERE status=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                Servis servis = new Servis();

                servis.setIdServis(rs.getInt("id_servis"));
                servis.setKodeServis(rs.getString("kode_servis"));
                servis.setNamaPelanggan(rs.getString("nama_pelanggan"));
                servis.setNoHp(rs.getString("no_hp"));
                servis.setKeluhan(rs.getString("keluhan"));
                servis.setBiaya(rs.getDouble("biaya"));
                servis.setStatus(rs.getString("status"));

                list.add(servis);
            }
        
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        
        return list;
    }
    
    public boolean updateServis(Servis servis) {
        
        boolean berhasil = false;

        try {

            String sql = "UPDATE servis SET nama_pelanggan=?, no_hp=?, keluhan=?, biaya=?, status=? WHERE kode_servis=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, servis.getNamaPelanggan());
            ps.setString(2, servis.getNoHp());
            ps.setString(3, servis.getKeluhan());
            ps.setDouble(4, servis.getBiaya());
            ps.setString(5, servis.getStatus());
            ps.setString(6, servis.getKodeServis());

            berhasil = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return berhasil;
    }

    public boolean hapusServis(String kodeServis) {

        boolean berhasil = false;

        try {

            String sql = "DELETE FROM Servis WHERE kode_Servis=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, kodeServis);

            berhasil = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return berhasil;
    }
    
    public List<Servis> cariServis(String keyword) {

        List<Servis> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM servis WHERE kode_servis LIKE ? OR nama_pelanggan LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {

                Servis servis = new Servis();

                servis.setIdServis(rs.getInt("id_servis"));
                servis.setKodeServis(rs.getString("kode_servis"));
                servis.setNamaPelanggan(rs.getString("nama_pelanggan"));
                servis.setNoHp(rs.getString("no_hp"));
                servis.setKeluhan(rs.getString("keluhan"));
                servis.setBiaya(rs.getDouble("biaya"));
                servis.setStatus(rs.getString("status"));

                list.add(servis);

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}
