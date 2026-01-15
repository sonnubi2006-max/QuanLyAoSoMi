package repository;

import untils.DBConnect;
import entity.LichSuHoaDon;
import response.LichSuHoaDon_Response;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class LichSuHoaDonRepos {
    private static Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    
    // Lấy danh sách lịch sử hóa đơn của khách hàng theo mã khách hàng
    public ArrayList<LichSuHoaDon> getAll(String maKhachHang) {
        ArrayList<LichSuHoaDon> listHD = new ArrayList<>();
        String sql = """
                    SELECT 
                        dbo.KhachHang.ma_khach_hang, 
                        dbo.HoaDon.ma_hoa_don, 
                        dbo.HoaDon.ngay_tao AS ngay_dat_hang,  
                        dbo.HoaDon.thanh_tien  
                    FROM   
                        dbo.KhachHang 
                    INNER JOIN
                        dbo.HoaDon 
                    ON 
                        dbo.KhachHang.id_khach_hang = dbo.HoaDon.id_khach_hang  
                    WHERE  
                        dbo.KhachHang.ma_khach_hang = ?;
                 """;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maKhachHang);

            rs = ps.executeQuery();
            while (rs.next()) {
                LichSuHoaDon hd = new LichSuHoaDon();
                hd.setMaKhachHang(rs.getString(1));  // Gán mã khách hàng
                hd.setMa(rs.getString(2));  // Gán mã hóa đơn
                hd.setNgayTao(rs.getDate(3));  // Gán ngày tạo
                hd.setThanhTien(rs.getBigDecimal(4));  // Gán thành tiền
                listHD.add(hd);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Không thể lấy hóa đơn theo mã khách hàng", e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return listHD;
    }
    
    // Lấy chi tiết hóa đơn theo ID
    public ArrayList<LichSuHoaDon_Response> getAll2(Integer idHoaDon) {
    ArrayList<LichSuHoaDon_Response> list = new ArrayList<>();

    String sql = """
        SELECT DISTINCT 
            HoaDon.id_hoa_don AS HoaDonId, 
            NhanVien.ma_nhan_vien AS MaNhanVien, 
            HoaDon.ho_ten_khach_hang AS HoTenKhachHang, 
            HoaDon.ngay_tao AS NgayTao
        FROM 
            HoaDon 
        INNER JOIN
            NhanVien ON HoaDon.id_nhan_vien = NhanVien.id_nhan_vien 
        INNER JOIN
            HoaDonChiTiet ON HoaDon.id_hoa_don = HoaDonChiTiet.id_hoa_don
        WHERE 
            HoaDon.id_hoa_don = ? 
            AND HoaDon.trang_thai = 1;
    """;

    try {
        con = DBConnect.getConnection();
        ps = con.prepareStatement(sql);
        ps.setObject(1, idHoaDon);
        rs = ps.executeQuery();

        while (rs.next()) {
            LichSuHoaDon_Response response = LichSuHoaDon_Response.builder()
                    .id(rs.getInt("HoaDonId"))
                    .maNhanVien(rs.getString("MaNhanVien"))
                    .hoTenKhachHang(rs.getString("HoTenKhachHang"))
                    .ngayTao(rs.getDate("NgayTao"))
                    .build();

            list.add(response);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

}
