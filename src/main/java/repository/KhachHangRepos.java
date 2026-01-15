package repository;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import untils.DBConnect;
import entity.KhachHangModel;
import java.time.LocalDate;
import java.sql.Date;

public class KhachHangRepos {
    private static Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql = null;
    
    // Lấy tất cả khách hàng
    public ArrayList<KhachHangModel> getAll() {
        ArrayList<KhachHangModel> listKH = new ArrayList<>();
        sql = "SELECT id_khach_hang, ma_khach_hang, ho_ten, so_dien_thoai, email, dia_chi, gioi_tinh, ngay_sinh FROM KhachHang";
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                KhachHangModel kh = new KhachHangModel();
                kh.setIdKH(rs.getInt(1)); // Gán id_khach_hang
                kh.setMaKH(rs.getString(2));
                kh.setHoTen(rs.getString(3));
                kh.setSdt(rs.getString(4));
                kh.setEmail(rs.getString(5));
                kh.setDiaChi(rs.getString(6));
                kh.setGioiTinh(rs.getBoolean(7));
                Date sqlDate = rs.getDate(8);
                kh.setNgaySinh(sqlDate != null ? sqlDate.toLocalDate() : null);
                listKH.add(kh);
            }
            return listKH;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Lấy tất cả danh sách khách hàng
    public ArrayList<KhachHangModel> TatCaDS() {
        return getAll(); // Sử dụng phương thức getAll() vì nó đã thực hiện cùng một công việc
    }
    
    // Thêm khách hàng mới
    public Integer add(KhachHangModel n) {
        String sql = """
                     INSERT INTO [dbo].[KhachHang]
                                ([ma_khach_hang]
                                ,[ho_ten]
                                ,[so_dien_thoai]
                                ,[email]
                                ,[dia_chi]
                                ,[gioi_tinh]
                                ,[ngay_sinh])
                      VALUES (?,?,?,?,?,?,?)""";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement pstm = cn.prepareStatement(sql)) {
            pstm.setObject(1, n.getMaKH());
            pstm.setObject(2, n.getHoTen());
            pstm.setObject(3, n.getSdt());
            pstm.setObject(4, n.getEmail());
            pstm.setObject(5, n.getDiaChi());
            pstm.setObject(6, n.getGioiTinh());
            pstm.setObject(7, java.sql.Date.valueOf(n.getNgaySinh()));

            return pstm.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    // Cập nhật thông tin khách hàng
    public Integer update(KhachHangModel n) {
        String sql = """
                 UPDATE [dbo].[KhachHang] SET
                     ho_ten= ?
                    ,so_dien_thoai= ?
                    ,email= ?
                    ,dia_chi= ?
                    ,gioi_tinh= ?
                    ,ngay_sinh= ?
                 WHERE ma_khach_hang = ?""";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement pstm = cn.prepareStatement(sql)) {

            pstm.setObject(1, n.getHoTen());
            pstm.setObject(2, n.getSdt());
            pstm.setObject(3, n.getEmail());
            pstm.setObject(4, n.getDiaChi());
            pstm.setObject(5, n.getGioiTinh());

            if (n.getNgaySinh() != null) {
                pstm.setObject(6, java.sql.Date.valueOf(n.getNgaySinh()));
            } else {
                pstm.setNull(6, java.sql.Types.DATE);  // Gán null nếu ngày sinh là null
            }

            pstm.setObject(7, n.getMaKH());

            return pstm.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("SQL Error: " + ex.getMessage());
            ex.printStackTrace();
            return null;
        }
    }

    // Xóa khách hàng
    public boolean delete(String id) {
        String sql = "DELETE FROM [dbo].[KhachHang] WHERE ma_khach_hang = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
            return false;
        }
    }

    // Tìm kiếm khách hàng theo mã hoặc số điện thoại
    public ArrayList<KhachHangModel> search(String keyword) {
        String sql = "SELECT id_khach_hang, ma_khach_hang, ho_ten, so_dien_thoai, email, dia_chi, gioi_tinh, ngay_sinh "
                   + "FROM dbo.KhachHang "
                   + "WHERE ma_khach_hang LIKE ? "
                   + "OR so_dien_thoai LIKE ?";

        ArrayList<KhachHangModel> lists = new ArrayList<>();
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String searchString = "%" + keyword + "%";
            ps.setString(1, searchString);
            ps.setString(2, searchString);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LocalDate ngaySinh = null;
                java.sql.Date ngaySinhSql = rs.getDate("ngay_sinh");
                if (ngaySinhSql != null) {
                    ngaySinh = ngaySinhSql.toLocalDate();
                }

                lists.add(new KhachHangModel(
                    rs.getInt("id_khach_hang"),
                    rs.getString("ma_khach_hang"),
                    rs.getString("ho_ten"),
                    rs.getString("so_dien_thoai"),
                    rs.getString("email"),
                    rs.getString("dia_chi"),
                    rs.getBoolean("gioi_tinh"),
                    ngaySinh
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return lists;
    }
}
