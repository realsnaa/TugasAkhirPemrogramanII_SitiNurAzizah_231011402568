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
import model.Produk;

/**
 *
 * @author Azizah
 */
public class ProdukDAO {
    private final Connection conn;
    
    public ProdukDAO() {
        conn = KoneksiDatabase.getConnection();
    }
    
    public boolean simpanProduk(Produk produk) {
        
        boolean berhasil = false;
        
    try {
        
        String sql = "INSERT INTO produk(kode_produk,nama_produk,kategori,stok,harga,status) VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        
        ps.setString(1, produk.getKodeProduk());
        ps.setString(2, produk.getNamaProduk());
        ps.setString(3, produk.getKategori());
        ps.setInt(4, produk.getStok());
        ps.setDouble(5, produk.getHarga());
        ps.setString(6, produk.getStatus());

        berhasil = ps.executeUpdate() > 0;
        
    } catch (SQLException e) {
        System.out.println(e.getMessage());
        }
    
        return berhasil;
    }
    
    public List<Produk> getAllProduk() {

        List<Produk> list = new ArrayList<>();

        try {
            
            String sql = "SELECT * FROM produk";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                Produk produk = new Produk();

                produk.setIdProduk(rs.getInt("id_produk"));
                produk.setKodeProduk(rs.getString("kode_produk"));
                produk.setNamaProduk(rs.getString("nama_produk"));
                produk.setKategori(rs.getString("kategori"));
                produk.setStok(rs.getInt("stok"));
                produk.setHarga(rs.getDouble("harga"));
                produk.setStatus(rs.getString("status"));

                list.add(produk);
            }
        
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        
        return list;
    }

    public boolean updateProduk(Produk produk) {
        
        boolean berhasil = false;

        try {

            String sql = "UPDATE produk SET nama_produk=?, kategori=?, stok=?, harga=?, status=? WHERE kode_produk=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, produk.getNamaProduk());
            ps.setString(2, produk.getKategori());
            ps.setInt(3, produk.getStok());
            ps.setDouble(4, produk.getHarga());
            ps.setString(5, produk.getStatus());
            ps.setString(6, produk.getKodeProduk());

            berhasil = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return berhasil;
    }

    public boolean hapusProduk(String kodeProduk) {

        boolean berhasil = false;

        try {

            String sql = "DELETE FROM produk WHERE kode_produk=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, kodeProduk);

            berhasil = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return berhasil;
    }
    
    public List<Produk> cariProduk(String keyword) {

        List<Produk> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM produk WHERE kode_produk LIKE ? OR nama_produk LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {

                Produk produk = new Produk();

                produk.setIdProduk(rs.getInt("id_produk"));
                produk.setKodeProduk(rs.getString("kode_produk"));
                produk.setNamaProduk(rs.getString("nama_produk"));
                produk.setKategori(rs.getString("kategori"));
                produk.setStok(rs.getInt("stok"));
                produk.setHarga(rs.getDouble("harga"));
                produk.setStatus(rs.getString("status"));

                list.add(produk);

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}
