/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.time.LocalDate;

/**
 *
 * @author tuand
 */
public class KhachHangModel {
    private Integer idKH;
    private String maKH;
    private String hoTen;
    private String sdt;
    private String email;
    private String diaChi;
    private Boolean gioiTinh;
    private LocalDate ngaySinh;

    public KhachHangModel() {
    }

    public KhachHangModel(Integer idKH, String maKH, String hoTen, String sdt, String email, String diaChi, Boolean gioiTinh, LocalDate ngaySinh) {
        this.idKH = idKH;
        this.maKH = maKH;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.email = email;
        this.diaChi = diaChi;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
    }

    public Integer getIdKH() {
        return idKH;
    }

    public void setIdKH(Integer idKH) {
        this.idKH = idKH;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public Boolean getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(Boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }
    
    

    
    
    public Object[] toDataRow(){
        return new Object[]{this.getMaKH(),this.getHoTen(),this.getSdt(),this.getEmail(),this.getDiaChi(),this.getGioiTinh()?"Nam":"Nữ",this.getNgaySinh()};
    }
            
}
