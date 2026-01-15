/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import untils.DBConnect;
import entity.SanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class SanPhamRepo {

    // Lấy tất cả sản phẩm
    public ArrayList<SanPham> getAll() {
        String sql = """
            SELECT 
                sp.id_san_pham,
                sp.ma_san_pham,
                sp.ten_san_pham,
                sp.trang_thai
            FROM 
                SanPham sp
        """;

        ArrayList<SanPham> list = new ArrayList<>();
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                SanPham sanPham = new SanPham();
                sanPham.setIdSanPham(rs.getInt("id_san_pham"));
                sanPham.setMaSanPham(rs.getString("ma_san_pham"));
                sanPham.setTenSanPham(rs.getString("ten_san_pham"));
                sanPham.setTrangThai(rs.getInt("trang_thai"));

                list.add(sanPham);
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
            return null;
        }
    }

    // Thêm sản phẩm
    public boolean add(SanPham sanPham) {
        int check = 0;
        String sql = """
            INSERT INTO SanPham
                (ma_san_pham, ten_san_pham, trang_thai)
            VALUES
                (?, ?, ?)
        """;

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sanPham.getMaSanPham());
            ps.setString(2, sanPham.getTenSanPham());
            ps.setInt(3, sanPham.getTrangThai());
            check = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return check > 0;
    }

    // Cập nhật sản phẩm
    public boolean update(SanPham sanPham) {
        int check = 0;
        String sql = """
            UPDATE SanPham
            SET 
                ten_san_pham = ?,
                trang_thai = ?
            WHERE 
                id_san_pham = ?
        """;

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sanPham.getTenSanPham());
            ps.setInt(2, sanPham.getTrangThai());
            ps.setInt(3, sanPham.getIdSanPham());
            check = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return check > 0;
    }

    // Xóa sản phẩm
    public boolean delete(int idSanPham) {
        int check = 0;
        String sql = """
            DELETE FROM SanPham
            WHERE id_san_pham = ?
        """;

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSanPham);
            check = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return check > 0;
    }

    // Tìm kiếm sản phẩm
    public ArrayList<SanPham> search(String keyword) {
        String sql = """
            SELECT 
                sp.id_san_pham,
                sp.ma_san_pham,
                sp.ten_san_pham,
                sp.trang_thai
            FROM 
                SanPham sp
            WHERE 
                sp.ten_san_pham LIKE ?
        """;

        ArrayList<SanPham> list = new ArrayList<>();
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                SanPham sanPham = new SanPham();
                sanPham.setIdSanPham(rs.getInt("id_san_pham"));
                sanPham.setMaSanPham(rs.getString("ma_san_pham"));
                sanPham.setTenSanPham(rs.getString("ten_san_pham"));
                sanPham.setTrangThai(rs.getInt("trang_thai"));

                list.add(sanPham);
            }
        } catch (SQLException e) {
            e.printStackTrace(System.out);
            JOptionPane.showMessageDialog(null, "Có lỗi xảy ra khi tìm kiếm sản phẩm", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return list;
    }
    
    
}
