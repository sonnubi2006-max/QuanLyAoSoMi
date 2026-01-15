/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package response;

/**
 *
 * @author Admin
 */
import lombok.*;
@Builder
public class SanPhamChiTietResponse {
    private int idCTSP;
    private int soLuong;
    private double giaBan;
    private int trangThai;
    private String maSanPham;
    private String tenSanPham;  // Tên sản phẩm thay vì idSanPham
    private String mauSac;       // Thay vì idMau
    private String size;         // Thay vì idSize
    private String chatLieu;     // Thay vì idChatLieu

    // Constructor đầy đủ
    public SanPhamChiTietResponse(int idCTSP, int soLuong, double giaBan, int trangThai, String maSanPham, String tenSanPham, String mauSac, String size, String chatLieu) {
        this.idCTSP = idCTSP;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        this.trangThai = trangThai;
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.mauSac = mauSac;
        this.size = size;
        this.chatLieu = chatLieu;
    }


    // Getter và Setter
    public int getIdCTSP() { return idCTSP; }
    public void setIdCTSP(int idCTSP) { this.idCTSP = idCTSP; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getGiaBan() { return giaBan; }
    public void setGiaBan(double giaBan) { this.giaBan = giaBan; }

    public int getTrangThai() { return trangThai; }
    public void setTrangThai(int trangThai) { this.trangThai = trangThai; }

    public String getMaSanPham() {
        return maSanPham;
    }
    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }
    
    public String getTenSanPham() { return tenSanPham; }
    public void setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }

    public String getMauSac() { return mauSac; }
    public void setMauSac(String mauSac) { this.mauSac = mauSac; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getChatLieu() { return chatLieu; }
    public void setChatLieu(String chatLieu) { this.chatLieu = chatLieu; }

    @Override
    public String toString() {
        return "SanPhamChiTietResponse{" +
                "idCTSP=" + idCTSP +
                ", soLuong=" + soLuong +
                ", giaBan=" + giaBan +
                ", trangThai=" + trangThai +
                ", maSanPham=" + maSanPham +
                ", tenSanPham='" + tenSanPham + '\'' +
                ", mauSac='" + mauSac + '\'' +
                ", size='" + size + '\'' +
                ", chatLieu='" + chatLieu + '\'' +
                '}';
    }
}

