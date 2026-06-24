/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.ServisDAO;
import java.util.List;
import model.Servis;

/**
 *
 * @author Azizah
 */
public class ServisController {
    
    private final ServisDAO dao;
    
    public ServisController() {
        dao = new ServisDAO();
    }
    
    public boolean simpanServis(Servis servis) {
        return dao.simpanServis(servis);
    } 
     
    public boolean updateServis(Servis servis) {
        return dao.updateServis(servis);
    }
    
    public boolean hapusServis(String kodeServis) {
        return dao.hapusServis(kodeServis);
    }
    
    public List<Servis> getAllServis() {
        return dao.getAllServis();
    }
    
    public List<Servis> cariServis(String keyword) {
        return dao.cariServis(keyword);
    }
    
    public List<Servis> getServisByStatus(String status) {
        return dao.getServisByStatus(status);
    }
}
