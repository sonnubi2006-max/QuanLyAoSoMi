/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.sql.*;
import java.util.ArrayList;
import entity.KhachHang;
import untils.DBConnect;

/**
 *
 * @author Admin
 */
public class KhachHangRepo {

    private Connection con;

    public KhachHangRepo() {
        con = DBConnect.getConnection();
    }

    public ArrayList<KhachHang> getAll() {
        ArrayList<KhachHang> listKH = new ArrayList<>();
        String sql = "select id_khach_hang, ma_khach_hang, ho_ten, so_dien_thoai, email, dia_chi, gioi_tinh, ngay_sinh from KhachHang ";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                KhachHang kh = new KhachHang();
                kh.setIdKH(rs.getInt(1));
                kh.setMaKH(rs.getString(2));
                kh.setHoTen(rs.getString(3));
                kh.setSdt(rs.getString(4));
                kh.setEmail(rs.getString(5));
                kh.setDiaChi(rs.getString(6));
                kh.setGioiTinh(rs.getBoolean(7));
                kh.setNgaySinh(rs.getDate(8).toLocalDate());
                listKH.add(kh);
            }
            return listKH;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ArrayList<KhachHang> filterByGender(int gioiTinh) {
        ArrayList<KhachHang> listKH = new ArrayList<>();
        String sql = "SELECT id_khach_hang, ma_khach_hang, ho_ten, so_dien_thoai, email, dia_chi, gioi_tinh, ngay_sinh FROM KhachHang WHERE 1=1";

        // Thêm điều kiện lọc giới tính nếu cần
        if (gioiTinh != -1) {
            sql += " AND gioi_tinh = ?";
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            int index = 1;

            // Nếu lọc theo giới tính, gán giá trị
            if (gioiTinh != -1) {
                ps.setInt(index, gioiTinh);  // 1 cho Nam, 0 cho Nữ
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                KhachHang kh = new KhachHang();
                kh.setIdKH(rs.getInt("id_khach_hang"));
                kh.setMaKH(rs.getString("ma_khach_hang"));
                kh.setHoTen(rs.getString("ho_ten"));
                kh.setSdt(rs.getString("so_dien_thoai"));
                kh.setEmail(rs.getString("email"));
                kh.setDiaChi(rs.getString("dia_chi"));
                kh.setGioiTinh(rs.getBoolean("gioi_tinh"));
                kh.setNgaySinh(rs.getDate("ngay_sinh").toLocalDate());
                listKH.add(kh);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listKH;
    }

    public ArrayList<KhachHang> search(String keyword) {
        ArrayList<KhachHang> listKH = new ArrayList<>();
        // Sử dụng SQL để tìm kiếm theo từ khóa (có thể tìm kiếm trong nhiều trường)
        String sql = "SELECT * FROM KhachHang WHERE ma_khach_hang LIKE ? OR ho_ten LIKE ? OR so_dien_thoai LIKE ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            // Thêm dấu % để tìm kiếm từ khóa có thể xuất hiện ở bất kỳ đâu trong chuỗi
            ps.setString(1, "%" + keyword + "%");  // Tìm kiếm theo mã khách hàng
            ps.setString(2, "%" + keyword + "%");  // Tìm kiếm theo tên khách hàng
            ps.setString(3, "%" + keyword + "%");  // Tìm kiếm theo số điện thoại

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                KhachHang kh = new KhachHang();
                kh.setIdKH(rs.getInt("id_khach_hang"));
                kh.setMaKH(rs.getString("ma_khach_hang"));
                kh.setHoTen(rs.getString("ho_ten"));
                kh.setSdt(rs.getString("so_dien_thoai"));
                kh.setEmail(rs.getString("email"));
                kh.setDiaChi(rs.getString("dia_chi"));
                kh.setGioiTinh(rs.getBoolean("gioi_tinh"));
                kh.setNgaySinh(rs.getDate("ngay_sinh").toLocalDate());
                listKH.add(kh);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listKH;
    }

}
