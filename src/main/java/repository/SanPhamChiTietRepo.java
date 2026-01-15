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
import entity.*;
import response.SanPhamChiTietResponse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.*;
import javax.swing.JOptionPane;

/**
 *
 * @author admin
 */
public class SanPhamChiTietRepo {

    public ArrayList<SanPhamChiTietResponse> getAllSPCT() {
        String sql = """
                   SELECT 
                       SPCT.id_ctsp AS IDCTSP, 
                       SPCT.so_luong AS SO_LUONG, 
                       SPCT.gia_ban AS GIA_BAN, 
                       SPCT.trang_thai AS TRANG_THAI,
                       SP.ma_san_pham AS MA_SAN_PHAM,
                       SP.ten_san_pham AS TEN_SAN_PHAM,
                       MS.ten_mau AS MAU_SAC,
                       SZ.ten_size AS SIZE,
                       CL.ten_chat_lieu AS CHAT_LIEU
                   FROM SanPhamChiTiet SPCT
                   JOIN SanPham SP ON SPCT.id_san_pham = SP.id_san_pham
                   JOIN MauSac MS ON SPCT.id_mau = MS.id_mau
                   JOIN Size SZ ON SPCT.id_size = SZ.id_size
                   JOIN ChatLieu CL ON SPCT.id_chat_lieu = CL.id_chat_lieu;
                   """;
        ArrayList<SanPhamChiTietResponse> list = new ArrayList<>();
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                SanPhamChiTietResponse spctResponse = new SanPhamChiTietResponse(
                        rs.getInt("IDCTSP"),
                        rs.getInt("SO_LUONG"),
                        rs.getDouble("GIA_BAN"),
                        rs.getInt("TRANG_THAI"),
                        rs.getString("MA_SAN_PHAM"),
                        rs.getString("TEN_SAN_PHAM"),
                        rs.getString("MAU_SAC"),
                        rs.getString("SIZE"),
                        rs.getString("CHAT_LIEU")
                );
                list.add(spctResponse);
            }
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return list;
    }

    public boolean update(SanPhamChiTiet spct) {
        String sql = """
            UPDATE SanPhamChiTiet
            SET 
                so_luong = ?, 
                gia_ban = ?, 
                trang_thai = ?, 
                id_san_pham = ?, 
                id_mau = ?, 
                id_size = ?, 
                id_chat_lieu = ?
            WHERE id_ctsp = ?;
           """;
        int check = 0;
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, spct.getSoLuong());
            ps.setDouble(2, spct.getGiaBan());
            ps.setInt(3, spct.getTrangThai());
            ps.setInt(4, spct.getIdSanPham());
            ps.setInt(5, spct.getIdMau());
            ps.setInt(6, spct.getIdSize());
            ps.setInt(7, spct.getIdChatLieu());
            ps.setInt(8, spct.getIdCTSP());
            check = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Có lỗi xảy ra khi cập nhật sản phẩm chi tiết", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return check > 0;
    }

    public ArrayList<SanPhamChiTietResponse> search(String tenSanPham) {
        String sql = """
                   SELECT 
                       SPCT.id_ctsp AS IDCTSP, 
                       SPCT.so_luong AS SO_LUONG, 
                       SPCT.gia_ban AS GIA_BAN, 
                       SPCT.trang_thai AS TRANG_THAI,
                       SP.ma_san_pham AS MA_SAN_PHAM,
                       SP.ten_san_pham AS TEN_SAN_PHAM,
                       MS.ten_mau AS MAU_SAC,
                       SZ.ten_size AS SIZE,
                       CL.ten_chat_lieu AS CHAT_LIEU
                   FROM SanPhamChiTiet SPCT
                   JOIN SanPham SP ON SPCT.id_san_pham = SP.id_san_pham
                   JOIN MauSac MS ON SPCT.id_mau = MS.id_mau
                   JOIN Size SZ ON SPCT.id_size = SZ.id_size
                   JOIN ChatLieu CL ON SPCT.id_chat_lieu = CL.id_chat_lieu
                   WHERE SP.ten_san_pham LIKE ?;
                     """;
        ArrayList<SanPhamChiTietResponse> list = new ArrayList<>();
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + tenSanPham + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SanPhamChiTietResponse spctResponse = new SanPhamChiTietResponse(
                            rs.getInt("IDCTSP"),
                            rs.getInt("SO_LUONG"),
                            rs.getDouble("GIA_BAN"),
                            rs.getInt("TRANG_THAI"),
                            rs.getString("MA_SAN_PHAM"),
                            rs.getString("TEN_SAN_PHAM"),
                            rs.getString("MAU_SAC"),
                            rs.getString("SIZE"),
                            rs.getString("CHAT_LIEU")
                    );
                    list.add(spctResponse);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm sản phẩm chi tiết: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Có lỗi xảy ra khi tìm kiếm sản phẩm chi tiết", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        return list;
    }
    
    public ArrayList<String> getAllThem(String tenBang) {
    ArrayList<String> list = new ArrayList<>();
    String sql = "SELECT ten_" + tenBang.toLowerCase() + " FROM " + tenBang; 

    try (Connection con = DBConnect.getConnection(); 
         PreparedStatement ps = con.prepareStatement(sql); 
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            list.add(rs.getString(1)); // Lấy cột đầu tiên từ kết quả truy vấn
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}

    
    public void addThuocTinh(String tenBang, String maThuocTinh, String tenThuocTinh) throws SQLException {
    String sql = "INSERT INTO " + tenBang + " (ma_" + tenBang.toLowerCase() + ", ten_" + tenBang.toLowerCase() + ") VALUES (?, ?)";

    try (Connection con = DBConnect.getConnection(); 
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, maThuocTinh); // Mã thuộc tính (e.g., `ma_mau`)
        ps.setString(2, tenThuocTinh); // Tên thuộc tính (e.g., `ten_mau`)
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


    public boolean updateSoLuong(SanPhamChiTiet spct) {
    String sql = """
        UPDATE [dbo].[SanPhamChiTiet]
        SET [so_luong] = ?
        WHERE [id_ctsp] = ?
    """;
    int check = 0;
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, spct.getSoLuong()); // Số lượng sản phẩm
        ps.setInt(2, spct.getIdCTSP());  // ID chi tiết sản phẩm

        check = ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Có lỗi xảy ra khi cập nhật sản phẩm chi tiết", "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    return check > 0;
}

    public ArrayList<SanPhamChiTietResponse> LocSPCT(Integer mauSacId, Integer chatLieuId, Integer sizeId, Integer thuongHieuId) {
    String sql = """
        SELECT SPCT.id_ctsp, SP.ma_san_pham, SP.ten_san_pham, TH.ten_thuong_hieu, 
               MS.ten_mau, SZ.ten_size, CL.ten_chat_lieu, SPCT.so_luong, SPCT.gia_ban, SPCT.trang_thai
        FROM SanPhamChiTiet SPCT
        JOIN SanPham SP ON SPCT.id_san_pham = SP.id_san_pham
        JOIN MauSac MS ON SPCT.id_mau = MS.id_mau
        JOIN Size SZ ON SPCT.id_size = SZ.id_size
        JOIN ChatLieu CL ON SPCT.id_chat_lieu = CL.id_chat_lieu
        JOIN ThuongHieu TH ON SP.id_thuong_hieu = TH.id_thuong_hieu
        WHERE (SPCT.id_mau = ? OR ? IS NULL)
          AND (SPCT.id_chat_lieu = ? OR ? IS NULL)
          AND (SPCT.id_size = ? OR ? IS NULL)
          AND (SP.id_thuong_hieu = ? OR ? IS NULL);
    """;

    ArrayList<SanPhamChiTietResponse> list = new ArrayList<>();
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setObject(1, mauSacId);
        ps.setObject(2, mauSacId);
        ps.setObject(3, chatLieuId);
        ps.setObject(4, chatLieuId);
        ps.setObject(5, sizeId);
        ps.setObject(6, sizeId);
        ps.setObject(7, thuongHieuId);
        ps.setObject(8, thuongHieuId);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                SanPhamChiTietResponse spctResponse = new SanPhamChiTietResponse(
                        rs.getInt("id_ctsp"),
                        rs.getInt("so_luong"),
                        rs.getDouble("gia_ban"),
                        rs.getInt("trang_thai"),
                        rs.getString("ma_san_pham"),
                        rs.getString("ten_san_pham"),
                        rs.getString("ten_mau"),
                        rs.getString("ten_size"),
                        rs.getString("ten_chat_lieu")                       
                );
                list.add(spctResponse);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
    
    public MauSac selectByTenMau(String tenMau) {
    String sql = "SELECT id_mau, ten_mau, ma_mau FROM MauSac WHERE ten_mau LIKE ?";
        List<MauSac> lst = new ArrayList<>();
    try (Connection con = DBConnect.getConnection(); 
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, "%" + tenMau + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            MauSac ms = new MauSac(
                    rs.getInt("id_mau"), 
                    rs.getString("ma_mau"), 
                    rs.getString("ten_mau")
            );
            lst.add(ms);
        }
        if (!lst.isEmpty()) {
            return lst.get(0); // Trả về phần tử đầu tiên
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
    
    public ChatLieu selectByTenChatLieu(String tenChatLieu) {
    String sql = "SELECT id_chat_lieu, ma_chat_lieu, ten_chat_lieu FROM ChatLieu WHERE ten_chat_lieu LIKE ?";
    List<ChatLieu> lst = new ArrayList<>();
    try (Connection con = DBConnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, "%" + tenChatLieu + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            ChatLieu cl = new ChatLieu(
                    rs.getInt("id_chat_lieu"),
                    rs.getString("ma_chat_lieu"),
                    rs.getString("ten_chat_lieu")
            );
            lst.add(cl);
        }
        if (!lst.isEmpty()) {
            return lst.get(0); // Trả về phần tử đầu tiên
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}

    public Size selectByTenSize(String tenSize) {
    String sql = "SELECT id_size, ma_size, ten_size FROM Size WHERE ten_size LIKE ?";
    List<Size> lst = new ArrayList<>();
    try (Connection con = DBConnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, "%" + tenSize + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Size size = new Size(
                    rs.getInt("id_size"),
                    rs.getString("ma_size"),
                    rs.getString("ten_size")
            );
            lst.add(size);
        }
        if (!lst.isEmpty()) {
            return lst.get(0); // Trả về phần tử đầu tiên
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}


public ArrayList<SanPhamChiTietResponse> getProductDetailByIdProduct(Integer idSP) {
    String sql = """
           SELECT SPCT.id_ctsp, SP.ma_san_pham, SP.ten_san_pham, MS.ten_mau, SZ.ten_size, CL.ten_chat_lieu, 
                  SPCT.so_luong, SPCT.gia_ban, SPCT.trang_thai
           FROM SanPhamChiTiet SPCT
           JOIN SanPham SP ON SPCT.id_san_pham = SP.id_san_pham
           JOIN MauSac MS ON SPCT.id_mau = MS.id_mau
           JOIN Size SZ ON SPCT.id_size = SZ.id_size
           JOIN ChatLieu CL ON SPCT.id_chat_lieu = CL.id_chat_lieu
           WHERE SP.id_san_pham = ?
           """;

    ArrayList<SanPhamChiTietResponse> list = new ArrayList<>();
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idSP);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            SanPhamChiTietResponse spctResponse = new SanPhamChiTietResponse(
                    rs.getInt("id_ctsp"),
                    rs.getInt("so_luong"),
                    rs.getDouble("gia_ban"),
                    rs.getInt("trang_thai"),
                    rs.getString("ma_san_pham"),
                    rs.getString("ten_san_pham"),
                    rs.getString("ten_mau"),
                    rs.getString("ten_size"),
                    rs.getString("ten_chat_lieu")
                    
            );
            list.add(spctResponse);
        }
    } catch (SQLException e) {
        e.printStackTrace(System.out);
    }
    return list;
}

public SanPhamChiTietResponse getProductDetailResponseById(Integer idSPCT) {
    String sql = """
           SELECT SPCT.id_ctsp, SP.ma_san_pham, SP.ten_san_pham, MS.ten_mau, SZ.ten_size, CL.ten_chat_lieu, 
                  SPCT.so_luong, SPCT.gia_ban, SPCT.trang_thai
           FROM SanPhamChiTiet SPCT
           JOIN SanPham SP ON SPCT.id_san_pham = SP.id_san_pham
           JOIN MauSac MS ON SPCT.id_mau = MS.id_mau
           JOIN Size SZ ON SPCT.id_size = SZ.id_size
           JOIN ChatLieu CL ON SPCT.id_chat_lieu = CL.id_chat_lieu
           WHERE SPCT.id_ctsp = ?
           """;

    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idSPCT);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new SanPhamChiTietResponse(
                    rs.getInt("id_ctsp"),
                    rs.getInt("so_luong"),
                    rs.getDouble("gia_ban"),
                    rs.getInt("trang_thai"),
                    rs.getString("ma_san_pham"),
                    rs.getString("ten_san_pham"),
                    rs.getString("ten_mau"),
                    rs.getString("ten_size"),
                    rs.getString("ten_chat_lieu")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace(System.out);
    }
    return null;
}

public boolean updateStatus(Integer idCTSP, int trangThai) {
    String sql = """
        UPDATE [dbo].[SanPhamChiTiet]
        SET [trang_thai] = ?
        WHERE id_ctsp = ?
    """;
    int check = 0;
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setObject(1, trangThai);
        ps.setObject(2, idCTSP);

        check = ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Có lỗi xảy ra khi cập nhật trạng thái sản phẩm chi tiết", "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    return check > 0;
}

public SanPhamChiTiet getProductDetailById(Integer idCTSP) {
    String sql = """
        SELECT [id_ctsp], [so_luong], [gia_ban], [trang_thai],
               [id_san_pham], [id_mau], [id_size], [id_chat_lieu]
        FROM [dbo].[SanPhamChiTiet]
        WHERE id_ctsp = ?
    """;
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setObject(1, idCTSP);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new SanPhamChiTiet(
                rs.getInt("id_ctsp"),
                rs.getInt("so_luong"),
                rs.getDouble("gia_ban"),
                rs.getInt("trang_thai"),
                rs.getInt("id_san_pham"),
                rs.getInt("id_mau"),
                rs.getInt("id_size"),
                rs.getInt("id_chat_lieu")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace(System.out);
    }
    return null;
}

public int createNewProductDetail(SanPhamChiTiet spct) {
    String sql = """
        INSERT INTO [dbo].[SanPhamChiTiet]
        ([so_luong], [gia_ban], [trang_thai], 
         [id_san_pham], [id_mau], [id_size], [id_chat_lieu])
        VALUES (?, ?, ?, ?, ?, ?, ?)
    """;
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setObject(1, spct.getSoLuong());
        ps.setObject(2, spct.getGiaBan());
        ps.setObject(3, spct.getTrangThai());
        ps.setObject(4, spct.getIdSanPham());
        ps.setObject(5, spct.getIdMau());
        ps.setObject(6, spct.getIdSize());
        ps.setObject(7, spct.getIdChatLieu());

        return ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace(System.out);
    }
    return 0;
}

public int updateProductDetail(SanPhamChiTiet spct) {
    String sql = """
        UPDATE [dbo].[SanPhamChiTiet]
        SET [so_luong] = ?, [gia_ban] = ?, [trang_thai] = ?, 
            [id_san_pham] = ?, [id_mau] = ?, [id_size] = ?, [id_chat_lieu] = ?
        WHERE id_ctsp = ?
    """;
    try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setObject(1, spct.getSoLuong());
        ps.setObject(2, spct.getGiaBan());
        ps.setObject(3, spct.getTrangThai());
        ps.setObject(4, spct.getIdSanPham());
        ps.setObject(5, spct.getIdMau());
        ps.setObject(6, spct.getIdSize());
        ps.setObject(7, spct.getIdChatLieu());
        ps.setObject(8, spct.getIdCTSP());

        return ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace(System.out);
    }
    return 0;
}


}

