package entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author tuand
 */
public class LichSuHoaDon {
    private Integer id;
    private String ma;
    private Date ngayTao;
    private boolean trangThai;
    private Integer idKhachHang;
    private Integer idNhanVien;
    private String maKhachHang;
    private String maNhanVien;
    private BigDecimal thanhTien;

    public LichSuHoaDon() {
    }

    public LichSuHoaDon(Integer id, String ma, Date ngayTao, boolean trangThai, Integer idKhachHang, Integer idNhanVien, String maKhachHang, String maNhanVien, BigDecimal thanhTien) {
        this.id = id;
        this.ma = ma;
        this.ngayTao = ngayTao;
        this.trangThai = trangThai;
        this.idKhachHang = idKhachHang;
        this.idNhanVien = idNhanVien;
        this.maKhachHang = maKhachHang;
        this.maNhanVien = maNhanVien;
        this.thanhTien = thanhTien;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public Date getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Date ngayTao) {
        this.ngayTao = ngayTao;
    }

    public boolean isTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }

    public Integer getIdKhachHang() {
        return idKhachHang;
    }

    public void setIdKhachHang(Integer idKhachHang) {
        this.idKhachHang = idKhachHang;
    }

    public Integer getIdNhanVien() {
        return idNhanVien;
    }

    public void setIdNhanVien(Integer idNhanVien) {
        this.idNhanVien = idNhanVien;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public void setMaKhachHang(String maKhachHang) {
        this.maKhachHang = maKhachHang;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public BigDecimal getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(BigDecimal thanhTien) {
        this.thanhTien = thanhTien;
    }

    
}
