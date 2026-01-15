/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Admin
 */
public class NhanVien {
    private int id;
    private String maNV;
    private String hoten;
    private int chucVu;
    private String email;
    private String sdt;
    private int gioiTinh;
    private int trangThai;
    private String diaChi;
    private String tenDangNhap;
    private String matKhau;

    public NhanVien() {
    }

    public NhanVien(int id, String maNV, String hoten, int chucVu, String email, String sdt, int gioiTinh, int trangThai, String diaChi, String tenDangNhap, String matKhau) {
        this.id = id;
        this.maNV = maNV;
        this.hoten = hoten;
        this.chucVu = chucVu;
        this.email = email;
        this.sdt = sdt;
        this.gioiTinh = gioiTinh;
        this.trangThai = trangThai;
        this.diaChi = diaChi;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
    }

    public NhanVien(int id, String maNV, String hoten, int chucVu, String email, String sdt, int gioiTinh, int trangThai, String diaChi) {
        this.id = id;
        this.maNV = maNV;
        this.hoten = hoten;
        this.chucVu = chucVu;
        this.email = email;
        this.sdt = sdt;
        this.gioiTinh = gioiTinh;
        this.trangThai = trangThai;
        this.diaChi = diaChi;
    }

    public NhanVien(String maNV, String hoten, int chucVu, String email, String sdt, int gioiTinh, int trangThai, String diaChi) {
        this.maNV = maNV;
        this.hoten = hoten;
        this.chucVu = chucVu;
        this.email = email;
        this.sdt = sdt;
        this.gioiTinh = gioiTinh;
        this.trangThai = trangThai;
        this.diaChi = diaChi;
    }

    public NhanVien(String maNV, String hoten, int chucVu, String email, String sdt, int gioiTinh, int trangThai, String diaChi, String tenDangNhap, String matKhau) {
        this.maNV = maNV;
        this.hoten = hoten;
        this.chucVu = chucVu;
        this.email = email;
        this.sdt = sdt;
        this.gioiTinh = gioiTinh;
        this.trangThai = trangThai;
        this.diaChi = diaChi;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public int getChucVu() {
        return chucVu;
    }

    public void setChucVu(int chucVu) {
        this.chucVu = chucVu;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public int getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(int gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public int getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }
    
    
}
