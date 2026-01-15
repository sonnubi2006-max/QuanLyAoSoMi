/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package response;

import lombok.*;

@Builder
/**
 *
 * @author Admin
 */
public class SanPhamChiTiet_Respone {
    
    
    private int idCtsp;          // ID (STT)
    private String maSanPham;    // Mã sản phẩm
    private String tenSanPham;   // Tên sản phẩm
    private int soLuong;         // Số lượng
    private double giaBan;   // Giá bán
    private int trangThai;       // Trạng thái
    private String tenMau;       // Màu
    private String tenSize;      // Size
    private String tenChatLieu;  // Chất liệu

    public SanPhamChiTiet_Respone(int idCtsp, String maSanPham, String tenSanPham, int soLuong, double giaBan,
                                  int trangThai, String tenMau, String tenSize, String tenChatLieu) {
        this.idCtsp = idCtsp;
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        this.trangThai = trangThai;
        this.tenMau = tenMau;
        this.tenSize = tenSize;
        this.tenChatLieu = tenChatLieu;
    }

    public int getIdCtsp() {
        return idCtsp;
    }

    public void setIdCtsp(int idCtsp) {
        this.idCtsp = idCtsp;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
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

    public String getTenMau() {
        return tenMau;
    }

    public void setTenMau(String tenMau) {
        this.tenMau = tenMau;
    }

    public String getTenSize() {
        return tenSize;
    }

    public void setTenSize(String tenSize) {
        this.tenSize = tenSize;
    }

    public String getTenChatLieu() {
        return tenChatLieu;
    }

    public void setTenChatLieu(String tenChatLieu) {
        this.tenChatLieu = tenChatLieu;
    }

    @Override
    public String toString() {
        return "SanPhamChiTiet_Respone{" + "idCtsp=" + idCtsp + ", maSanPham=" + maSanPham + ", tenSanPham=" + tenSanPham + ", soLuong=" + soLuong + ", giaBan=" + giaBan + ", trangThai=" + trangThai + ", tenMau=" + tenMau + ", tenSize=" + tenSize + ", tenChatLieu=" + tenChatLieu + '}';
    }
    
    
}
