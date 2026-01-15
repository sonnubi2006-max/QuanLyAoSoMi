/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import untils.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import response.HoaDonCT_Response;

/**
 *
 * @author Admin
 */
public class HoaDonChiTiet_Repo {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    public ArrayList<HoaDonCT_Response> getAll(Integer hoaDonID) {
    ArrayList<HoaDonCT_Response> list = new ArrayList<>();

    // Bước 1: Tạo câu lệnh SQL
    String sql = """
                SELECT 
                    hct.id_hdct AS Id,
                    sp.ma_san_pham AS MA_SAN_PHAM,
                    sp.ten_san_pham AS TEN,
                    ms.ten_mau AS MAU_SAC,
                    s.ten_size AS SIZE,
                    cl.ten_chat_lieu AS CHAT_LIEU,
                    hct.so_luong AS SO_LUONG,
                    spct.gia_ban AS DON_GIA,
                    hct.thanh_tien AS THANH_TIEN,
                    hct.id_ctsp AS ID_SPCT
                FROM 
                    HoaDonChiTiet hct
                JOIN 
                    SanPhamChiTiet spct ON hct.id_ctsp = spct.id_ctsp
                JOIN 
                    SanPham sp ON spct.id_san_pham = sp.id_san_pham
                JOIN 
                    MauSac ms ON spct.id_mau = ms.id_mau
                JOIN 
                    Size s ON spct.id_size = s.id_size
                JOIN 
                    ChatLieu cl ON spct.id_chat_lieu = cl.id_chat_lieu
                WHERE 
                    hct.id_hoa_don = ?
            """;

    // Bước 2: Mở kết nối và thực thi truy vấn
    try {
        con = DBConnect.getConnection(); // Kết nối cơ sở dữ liệu
        ps = con.prepareStatement(sql);
        ps.setObject(1, hoaDonID); // Gán tham số cho câu lệnh SQL

        rs = ps.executeQuery(); // Thực thi truy vấn

        // Bước 3: Lấy dữ liệu từ ResultSet
        while (rs.next()) {
            HoaDonCT_Response response = HoaDonCT_Response.builder()
                    .id(rs.getInt(1)) // ID hóa đơn chi tiết
                    .maSP(rs.getString(2)) // Mã sản phẩm
                    .tenSP(rs.getString(3)) // Tên sản phẩm
                    .tenMau(rs.getString(4)) // Tên màu
                    .tenSize(rs.getString(5)) // Tên size
                    .tenChatLieu(rs.getString(6)) // Chất liệu
                    .soLuong(rs.getInt(7)) // Số lượng
                    .giaBan(rs.getDouble(8)) // Đơn giá
                    .thanhTien(rs.getDouble(9)) // Thành tiền
                    .ctspID(rs.getInt(10)) // ID sản phẩm chi tiết
                    .build();

            list.add(response); // Thêm đối tượng vào danh sách
        }

    } catch (Exception e) {
            e.printStackTrace();

        }

        return list;
    }
}

