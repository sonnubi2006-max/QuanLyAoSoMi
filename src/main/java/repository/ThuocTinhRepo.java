/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

/**
 *
 * @author Admin
 */

import untils.DBConnect;
import java.sql.*;
import java.util.ArrayList;
import entity.*;

public class ThuocTinhRepo {

    public ArrayList<Object[]> getAllThuocTinh(String tenBang) {
        ArrayList<Object[]> listThuocTinh = new ArrayList<>();
        String query = "SELECT * FROM " + tenBang;

        try (Connection conn = DBConnect.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(query); 
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                if (tenBang.equalsIgnoreCase("MauSac")) {
                    String maMau = rs.getString("ma_mau");
                    String tenMau = rs.getString("ten_mau");
                    listThuocTinh.add(new Object[]{maMau, tenMau});
                } else if (tenBang.equalsIgnoreCase("Size")) {
                    String maSize = rs.getString("ma_size");
                    String tenSize = rs.getString("ten_size");
                    listThuocTinh.add(new Object[]{maSize, tenSize});
                } else if (tenBang.equalsIgnoreCase("ChatLieu")) {
                    String maChatLieu = rs.getString("ma_chat_lieu");
                    String tenChatLieu = rs.getString("ten_chat_lieu");
                    listThuocTinh.add(new Object[]{maChatLieu, tenChatLieu});
                } else {
                    // Xử lý các bảng khác nếu cần
                    String maThuocTinh = rs.getString(1); // Cột đầu tiên là mã
                    String tenThuocTinh = rs.getString(2); // Cột thứ hai là tên
                    listThuocTinh.add(new Object[]{maThuocTinh, tenThuocTinh});
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listThuocTinh;
    }
    
    private String getColumnNameForTable(String tenBang) {
    switch (tenBang.toUpperCase()) {
        case "MAU_SAC":
            return "ma_mau";
        case "SIZE":
            return "ma_size";
        case "CHAT_LIEU":
            return "ma_chat_lieu";
        default:
            return "ma_" + tenBang.toLowerCase(); // Trường hợp mặc định
    }
}
    
    public boolean kiemTraMaThuocTinhTonTai(String tenBang, String maThuocTinh) throws SQLException {
    String sql = "SELECT COUNT(*) FROM " + tenBang + " WHERE " + getColumnNameForTable(tenBang) + " = ?";
    try (Connection conn = DBConnect.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, maThuocTinh);
        try (ResultSet rs = pstmt.executeQuery()) {
            return rs.next() && rs.getInt(1) > 0;
        }
    }
}

public void addThuocTinh(String tenBang, String maThuocTinh, String tenThuocTinh) throws SQLException {
    String sql = "INSERT INTO " + tenBang + "(ma_" + tenBang.toLowerCase() + ", ten_" + tenBang.toLowerCase() + ") VALUES (?, ?)";
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, maThuocTinh);
        ps.setString(2, tenThuocTinh);
        ps.executeUpdate();
    }
}


public void updateThuocTinh(String tenBang, String maThuocTinh, String tenThuocTinhMoi) throws SQLException {
    String sql = "UPDATE " + tenBang + " SET ten_" + tenBang.toLowerCase() + " = ? WHERE " + getColumnNameForTable(tenBang) + " = ?";
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, tenThuocTinhMoi);
        ps.setString(2, maThuocTinh);
        ps.executeUpdate();
    }
}

public void deleteThuocTinh(String tenBang, String maThuocTinh) throws SQLException {
    String sql = "DELETE FROM " + tenBang + " WHERE " + getColumnNameForTable(tenBang) + " = ?";
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, maThuocTinh);
        ps.executeUpdate();
    }
}

public ArrayList<MauSac> getMauSac() {
    ArrayList<MauSac> listMauSac = new ArrayList<>();
    String query = "SELECT id_mau, ma_mau, ten_mau FROM MauSac";
    try (Connection conn = DBConnect.getConnection(); 
         Statement stmt = conn.createStatement(); 
         ResultSet rs = stmt.executeQuery(query)) {
        while (rs.next()) {
            MauSac mauSac = new MauSac();
            mauSac.setId(rs.getInt("id_mau"));
            mauSac.setMaMau(rs.getString("ma_mau"));
            mauSac.setTenMau(rs.getString("ten_mau"));
            listMauSac.add(mauSac);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return listMauSac;
}

public ArrayList<ChatLieu> getChatLieu() {
    ArrayList<ChatLieu> listChatLieu = new ArrayList<>();
    String query = "SELECT id_chat_lieu, ma_chat_lieu, ten_chat_lieu FROM ChatLieu";
    try (Connection conn = DBConnect.getConnection(); 
         Statement stmt = conn.createStatement(); 
         ResultSet rs = stmt.executeQuery(query)) {
        while (rs.next()) {
            ChatLieu chatLieu = new ChatLieu();
            chatLieu.setId(rs.getInt("id_chat_lieu"));
            chatLieu.setMaChatLieu(rs.getString("ma_chat_lieu"));
            chatLieu.setTenChatLieu(rs.getString("ten_chat_lieu"));
            listChatLieu.add(chatLieu);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return listChatLieu;
}

public ArrayList<Size> getSize() {
    ArrayList<Size> listSize = new ArrayList<>();
    String query = "SELECT id_size, ma_size, ten_size FROM Size";
    try (Connection conn = DBConnect.getConnection(); 
         Statement stmt = conn.createStatement(); 
         ResultSet rs = stmt.executeQuery(query)) {
        while (rs.next()) {
            Size size = new Size();
            size.setId(rs.getInt("id_size"));
            size.setMaSize(rs.getString("ma_size"));
            size.setTenSize(rs.getString("ten_size"));
            listSize.add(size);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return listSize;
}

}