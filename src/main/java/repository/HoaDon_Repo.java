/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import untils.DBConnect;
import entity.HoaDon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import response.HoaDon_Response;
/**
 *
 * @author Admin
 */
public class HoaDon_Repo {
    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    private String sql = null;
    
    public ArrayList<HoaDon_Response> getAll() {
    ArrayList<HoaDon_Response> list = new ArrayList<>();
    String sql = """
        SELECT 
            HoaDon.id_hoa_don AS HoaDonId, 
            HoaDon.ma_hoa_don AS MaHoaDon, 
            KhachHang.ho_ten AS TenKhachHang, 
            HoaDon.ngay_tao AS NgayTao, 
            KhachHang.so_dien_thoai AS SoDienThoai, 
            HoaDon.thanh_tien AS TongTien, 
            HoaDon.trang_thai AS TrangThai, 
            KhachHang.dia_chi AS DiaChi, 
            NhanVien.ma_nhan_vien AS MaNhanVien
        FROM 
            HoaDon
        INNER JOIN 
            KhachHang ON HoaDon.id_khach_hang = KhachHang.id_khach_hang
        INNER JOIN 
            NhanVien ON HoaDon.id_nhan_vien = NhanVien.id_nhan_vien;
        """;

    try {
        con = DBConnect.getConnection();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();
    
        while (rs.next()) {
            HoaDon_Response response = HoaDon_Response.builder()
                    .id(rs.getInt("HoaDonId"))                      // ID hóa đơn
                    .ma(rs.getString("MaHoaDon"))                   // Mã hóa đơn
                    .hoTenKhachHang(rs.getString("TenKhachHang"))   // Tên khách hàng
                    .ngayTao(rs.getDate("NgayTao"))                 // Ngày tạo
                    .sdt(rs.getString("SoDienThoai"))               // Số điện thoại
                    .thanhTien(rs.getDouble("TongTien"))            // Tổng tiền thanh toán
                    .trangThai(rs.getInt("TrangThai"))              // Trạng thái hóa đơn
                    .diaChi(rs.getString("DiaChi"))                 // Địa chỉ khách hàng
                    .maNhanVien(rs.getString("MaNhanVien"))         // Mã nhân viên
                    .build();
            list.add(response);
        }
    } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
}

    
    public ArrayList<HoaDon_Response> search(String keyword, Integer trangThai, Double minTongTien, Double maxTongTien) {
    ArrayList<HoaDon_Response> list = new ArrayList<>();
    String sql = """
        SELECT 
            HoaDon.id_hoa_don AS HoaDonId,
            HoaDon.ma_hoa_don AS MaHoaDon,
            KhachHang.ho_ten AS TenKhachHang,
            HoaDon.ngay_tao AS NgayTao,
            KhachHang.so_dien_thoai AS SoDienThoai,
            HoaDon.thanh_tien AS ThanhTien,
            HoaDon.trang_thai AS TrangThai,
            KhachHang.dia_chi AS DiaChi,
            NhanVien.ma_nhan_vien AS MaNhanVien
        FROM 
            HoaDon
        INNER JOIN 
            KhachHang ON HoaDon.id_khach_hang = KhachHang.id_khach_hang
        INNER JOIN 
            NhanVien ON HoaDon.id_nhan_vien = NhanVien.id_nhan_vien
        WHERE 
            (?=0 OR HoaDon.trang_thai = ?)
    """;

    // Nếu có từ khóa tìm kiếm, thêm điều kiện
    if (keyword != null && !keyword.isEmpty()) {
        sql += """
            AND (
                HoaDon.ma_hoa_don LIKE ? OR
                NhanVien.ma_nhan_vien LIKE ? OR
                KhachHang.ho_ten LIKE ? OR
                KhachHang.so_dien_thoai LIKE ? OR
                KhachHang.dia_chi LIKE ?
            )
        """;
    }

    // Nếu có điều kiện về min và max tổng tiền
    if (minTongTien != null && maxTongTien != null) {
        sql += " AND HoaDon.thanh_tien BETWEEN ? AND ?";
    }

    try {
        con = DBConnect.getConnection();
        ps = con.prepareStatement(sql);
        int index = 1;

        // Tham số trạng thái
        ps.setObject(index++, trangThai);
        ps.setObject(index++, trangThai);

        // Nếu có từ khóa tìm kiếm
        if (keyword != null && !keyword.isEmpty()) {
            String searchValue = "%" + keyword + "%";
            ps.setString(index++, searchValue); // mã hóa đơn
            ps.setString(index++, searchValue); // mã nhân viên
            ps.setString(index++, searchValue); // tên khách hàng
            ps.setString(index++, searchValue); // số điện thoại
            ps.setString(index++, searchValue); // địa chỉ
        }

        // Nếu có điều kiện tổng tiền
        if (minTongTien != null && maxTongTien != null) {
            ps.setDouble(index++, minTongTien);
            ps.setDouble(index++, maxTongTien);
        }

        rs = ps.executeQuery();

        // Lấy kết quả và chuyển thành đối tượng
        while (rs.next()) {
            HoaDon_Response response = HoaDon_Response.builder()
                .id(rs.getInt("HoaDonId"))
                .ma(rs.getString("MaHoaDon"))
                .hoTenKhachHang(rs.getString("TenKhachHang"))
                .ngayTao(rs.getDate("NgayTao"))
                .sdt(rs.getString("SoDienThoai"))
                .thanhTien(rs.getDouble("ThanhTien"))
                .trangThai(rs.getInt("TrangThai"))
                .diaChi(rs.getString("DiaChi"))
                .maNhanVien(rs.getString("MaNhanVien"))
                .build();

            list.add(response);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}


}
