/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import untils.DBConnect;

public class LoginRepo {

    private int userRole = -1;

    public boolean authenticate(String username, String password) {
        String sql = "SELECT * FROM TaiKhoan WHERE ten_dang_nhap = ? AND mat_khau = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                userRole = rs.getInt("chuc_vu"); // Lấy vai trò
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getUserRole() {
        return userRole;
    }

}
