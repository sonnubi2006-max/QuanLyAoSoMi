/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import entity.NhanVien;
import untils.DBConnect;

/**
 *
 * @author Admin
 */
public class NhanVienRepo {

    private Connection con = null;

    public NhanVienRepo() {
        con = DBConnect.getConnection();
    }

    public ArrayList<NhanVien> getAll() {
        String sql = """
                     SELECT [id_nhan_vien]
                           ,[ma_nhan_vien]
                           ,[ho_ten]
                           ,[chuc_vu]
                           ,[email]
                           ,[so_dien_thoai]
                           ,[gioi_tinh]
                           ,[trang_thai]
                           ,[dia_chi]
                       FROM [QuanLyBanAo].[dbo].[NhanVien]
                     """;
        ArrayList<NhanVien> danhSach = new ArrayList<>();
        try {
            PreparedStatement ps = this.con.prepareStatement(sql);
            ps.execute();
            ResultSet rs = ps.getResultSet();
            while (rs.next()) {
                danhSach.add(new NhanVien(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getInt(7),
                        rs.getInt(8),
                        rs.getString(9)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return danhSach;
    }


    public boolean themNhanVien(NhanVien nv) {
        if (checkMaNhanVienTrung(nv.getMaNV())) {
            JOptionPane.showMessageDialog(null,
                    "Mã nhân viên đã tồn tại. Vui lòng chọn mã khác.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (checkSoDienThoaiTrung(nv.getSdt())) {
            JOptionPane.showMessageDialog(null,
                    "Số điện thoại đã được sử dụng. Vui lòng chọn số khác.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (checkEmailTrung(nv.getEmail())) {
            JOptionPane.showMessageDialog(null,
                    "Email đã được sử dụng. Vui lòng chọn email khác.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!isSoDienThoaiHopLe(nv.getSdt())) {
            JOptionPane.showMessageDialog(null,
                    "Số điện thoại phải có 10 chữ số.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!isHoTenHopLe(nv.getHoten())) {
            JOptionPane.showMessageDialog(null,
                    "Họ tên không được chứa số.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (isFieldEmpty(nv.getMaNV()) || isFieldEmpty(nv.getHoten())
                || isFieldEmpty(nv.getEmail()) || isFieldEmpty(nv.getSdt())
                || isFieldEmpty(nv.getDiaChi())) {
            JOptionPane.showMessageDialog(null,
                    "Các trường thông tin không được để trống.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        String sql = """
                 INSERT INTO NhanVien (ma_nhan_vien, ho_ten, chuc_vu, email, so_dien_thoai, gioi_tinh, trang_thai, dia_chi)
                 VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                 """;
        try {
            PreparedStatement ps = this.con.prepareStatement(sql);
            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getHoten());
            ps.setInt(3, nv.getChucVu());
            ps.setString(4, nv.getEmail());
            ps.setString(5, nv.getSdt());
            ps.setInt(6, nv.getGioiTinh());
            ps.setInt(7, nv.getTrangThai());
            ps.setString(8, nv.getDiaChi());
            ps.execute();
            return true; // Thêm thành công
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Lỗi khi thêm nhân viên. Vui lòng thử lại.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean sua(NhanVien nv) {
        if (!isSoDienThoaiHopLe(nv.getSdt())) {
            JOptionPane.showMessageDialog(null,
                    "Số điện thoại phải có 10 chữ số.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (isFieldEmpty(nv.getMaNV()) || isFieldEmpty(nv.getHoten())
                || isFieldEmpty(nv.getEmail()) || isFieldEmpty(nv.getSdt())
                || isFieldEmpty(nv.getDiaChi())) {
            JOptionPane.showMessageDialog(null,
                    "Các trường thông tin không được để trống.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        String sql = """
                 UPDATE NhanVien 
                 SET ma_nhan_vien = ?, ho_ten = ?, chuc_vu = ?, email = ?, so_dien_thoai = ?, gioi_tinh = ?, trang_thai = ?, dia_chi = ?
                 WHERE id_nhan_vien = ?
                 """;
        try {
            PreparedStatement ps = this.con.prepareStatement(sql);
            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getHoten());
            ps.setInt(3, nv.getChucVu());
            ps.setString(4, nv.getEmail());
            ps.setString(5, nv.getSdt());
            ps.setInt(6, nv.getGioiTinh());
            ps.setInt(7, nv.getTrangThai());
            ps.setString(8, nv.getDiaChi());
            ps.setInt(9, nv.getId());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // Thành công nếu có ít nhất một dòng được cập nhật
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void xoa(int id) {
        String sql = """
                     DELETE FROM NhanVien WHERE id_nhan_vien = ?
                     """;
        try {
            PreparedStatement ps = this.con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public NhanVien timKiemNhanVienTheoSDT(String soDienThoai) {
        String sql = "SELECT * FROM NhanVien WHERE so_dien_thoai = ?";
        try {
            PreparedStatement ps = this.con.prepareStatement(sql);
            ps.setString(1, soDienThoai);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new NhanVien(
                        rs.getInt("id_nhan_vien"),
                        rs.getString("ma_nhan_vien"),
                        rs.getString("ho_ten"),
                        rs.getInt("chuc_vu"),
                        rs.getString("email"),
                        rs.getString("so_dien_thoai"),
                        rs.getInt("gioi_tinh"),
                        rs.getInt("trang_thai"),
                        rs.getString("dia_chi"),
                        rs.getString("ten_dang_nhap"),
                        rs.getString("mat_khau")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean checkSoDienThoaiTrung(String soDienThoai) {
        String sql = "SELECT * FROM NhanVien WHERE so_dien_thoai = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, soDienThoai);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean checkMaNhanVienTrung(String maNV) {
        String sql = """
             SELECT [id_nhan_vien]
                   ,[ma_nhan_vien]
                   ,[ho_ten]
                   ,[chuc_vu]
                   ,[email]
                   ,[so_dien_thoai]
                   ,[gioi_tinh]
                   ,[trang_thai]
                   ,[dia_chi]
             FROM [QuanLyBanAo].[dbo].[NhanVien]
             WHERE ma_nhan_vien = ?
             """;
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, maNV);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isSoDienThoaiHopLe(String soDienThoai) {
        return soDienThoai.matches("\\d{10}");
    }

    public boolean isFieldEmpty(String field) {
        return field == null || field.trim().isEmpty();
    }

    public boolean checkEmailTrung(String email) {
        String sql = "SELECT * FROM NhanVien WHERE email = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isHoTenHopLe(String hoTen) {
        // Kiểm tra họ tên chỉ chứa chữ cái và dấu cách
        return hoTen.matches("[\\p{L}\\s]+");
    }
//    public NhanVien getNhanVienByMaNV(String maNV) {
//        try {
//            String sql = "SELECT * FROM NhanVien WHERE ma_nhan_vien = ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, maNV);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return new NhanVien(
//                        rs.getInt("id_nhan_vien"),
//                        rs.getString("ma_nhan_vien"),
//                        rs.getString("ho_ten"),
//                        rs.getInt("chuc_vu"),
//                        rs.getString("email"),
//                        rs.getString("so_dien_thoai"),
//                        rs.getInt("gioi_tinh"),
//                        rs.getInt("trang_thai"),
//                        rs.getString("dia_chi"),
//                        rs.getString("ten_dang_nhap"),
//                        rs.getString("mat_khau")
//                );
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    // Cập nhật thông tin nhân viên
//    public boolean updateNhanVien(NhanVien nv) {
//        try {
//            String sql = "UPDATE NhanVien SET HoTen = ?, GioiTinh = ?, ChucVu = ?, Email = ?, SDT = ?, DiaChi = ?, TenDangNhap = ?, MatKhau = ? WHERE MaNV = ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, nv.getHoTen());
//            ps.setInt(2, nv.getGioiTinh());
//            ps.setString(3, nv.getChucVu());
//            ps.setString(4, nv.getEmail());
//            ps.setString(5, nv.getSdt());
//            ps.setString(6, nv.getDiaChi());
//            ps.setString(7, nv.getTenDangNhap());
//            ps.setString(8, nv.getMatKhau());
//            ps.setString(9, nv.getMaNV());
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
}
