/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.ProdukDAO;
import java.util.List;
import model.Produk;

/**
 *
 * @author Azizah
 */
public class ProdukController {
    
    private final ProdukDAO dao;
    
    public ProdukController() {
        dao = new ProdukDAO();
    }
    
    public boolean simpanProduk(Produk produk) {
        return dao.simpanProduk(produk);
    } 
     
    public boolean updateProduk(Produk produk) {
        return dao.updateProduk(produk);
    }
    
    public boolean hapusProduk(String kodeProduk) {
        return dao.hapusProduk(kodeProduk);
    }
    
    public List<Produk> getAllProduk() {
        return dao.getAllProduk();
    }
    
    public List<Produk> cariProduk(String keyword) {
        return dao.cariProduk(keyword);
    }
}
