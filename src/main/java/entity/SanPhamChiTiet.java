/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author THUY DUONG
 */
public class SanPhamChiTiet {
    private int idCTSP;
    private int soLuong;
    private double giaBan;
    private int trangThai;
    private int idSanPham;
    private int idMau;
    private int idSize;
    private int idChatLieu;

    // Constructor không tham số
    public SanPhamChiTiet() {}

    // Constructor đầy đủ
    public SanPhamChiTiet(int idCTSP, int soLuong, double giaBan, int trangThai, int idSanPham, int idMau, int idSize, int idChatLieu) {
        this.idCTSP = idCTSP;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        this.trangThai = trangThai;
        this.idSanPham = idSanPham;
        this.idMau = idMau;
        this.idSize = idSize;
        this.idChatLieu = idChatLieu;
    }

    public SanPhamChiTiet(int soLuong, double giaBan, int trangThai, int idSanPham, int idMau, int idSize, int idChatLieu) {
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        this.trangThai = trangThai;
        this.idSanPham = idSanPham;
        this.idMau = idMau;
        this.idSize = idSize;
        this.idChatLieu = idChatLieu;
    }
    
    

    // Getter và Setter
    public int getIdCTSP() {
        return idCTSP;
    }

    public void setIdCTSP(int idCTSP) {
        this.idCTSP = idCTSP;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public int getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }

    public int getIdSanPham() {
        return idSanPham;
    }

    public void setIdSanPham(int idSanPham) {
        this.idSanPham = idSanPham;
    }

    public int getIdMau() {
        return idMau;
    }

    public void setIdMau(int idMau) {
        this.idMau = idMau;
    }

    public int getIdSize() {
        return idSize;
    }

    public void setIdSize(int idSize) {
        this.idSize = idSize;
    }

    public int getIdChatLieu() {
        return idChatLieu;
    }

    public void setIdChatLieu(int idChatLieu) {
        this.idChatLieu = idChatLieu;
    }

    @Override
    public String toString() {
        return "SanPhamChiTiet{" +
                "idCTSP=" + idCTSP +
                ", soLuong=" + soLuong +
                ", giaBan=" + giaBan +
                ", trangThai=" + trangThai +
                ", idSanPham=" + idSanPham +
                ", idMau=" + idMau +
                ", idSize=" + idSize +
                ", idChatLieu=" + idChatLieu +
                '}';
    }
}
