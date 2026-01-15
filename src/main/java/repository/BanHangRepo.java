/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entity.HoaDon;
import entity.HoaDonChiTiet;
import java.awt.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import response.HoaDonChiTiet_Respone;
import response.HoaDon_Respone;
import response.SanPhamChiTiet_Respone;
import untils.DBConnect;

/**
 *
 * @author Admin
 */
public class BanHangRepo {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql = null;

    //Hàm tạo hóa đơn chờ mới;
    public Integer createInvoicePending(HoaDon invoice) {
        int result = 0;
        this.sql = "INSERT INTO HoaDon (ma_hoa_don,ngay_tao,ho_ten_khach_hang,dia_chi,so_dien_thoai,thanh_tien,id_khach_hang,id_nhan_vien,trang_thai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, invoice.getMaHoaDon());
            ps.setObject(2, invoice.getNgayTao());
            ps.setObject(3, invoice.getHoTenKhachHang());
            ps.setObject(4, invoice.getDiaChi());
            ps.setObject(5, invoice.getSoDienThoai());
            ps.setObject(6, invoice.getThanhTien());
            ps.setObject(7, invoice.getIdKhachHang());
            ps.setObject(8, invoice.getIdNhanVien());
            ps.setObject(9, invoice.getTrangThai());
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    //Hàm lấy spct theo id;
    public SanPhamChiTiet_Respone getProductDetailById(Integer idSPCT) {
        this.sql = """
                 SELECT 
                     spct.id_ctsp,
                     sp.ma_san_pham,
                     sp.ten_san_pham,
                     spct.so_luong,
                     spct.gia_ban,
                     spct.trang_thai,
                     ms.ten_mau,
                     sz.ten_size,
                     cl.ten_chat_lieu
                 FROM SanPhamChiTiet spct
                 JOIN SanPham sp ON spct.id_san_pham = sp.id_san_pham
                 JOIN MauSac ms ON spct.id_mau = ms.id_mau
                 JOIN Size sz ON spct.id_size = sz.id_size
                 JOIN ChatLieu cl ON spct.id_chat_lieu = cl.id_chat_lieu where spct.id_spct = ?;
                 """;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, idSPCT);
            rs = ps.executeQuery();
            while (rs.next()) {
                SanPhamChiTiet_Respone sp = new SanPhamChiTiet_Respone(
                        rs.getInt("stt"),
                        rs.getString("ma_san_pham"),
                        rs.getString("ten_san_pham"),
                        rs.getInt("so_luong"),
                        rs.getDouble("gia_ban"),
                        rs.getInt("trang_thai"),
                        rs.getString("ten_mau"),
                        rs.getString("ten_size"),
                        rs.getString("ten_chat_lieu")
                );
                return sp;
            }
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }

        return null;
    }

    //Hàm hủy hóa đơn chưa phát sinh hdct;
    public int cancelInvoie(Integer idHD) {
        this.sql = "UPDATE HoaDon SET trang_thai = 3, thanh_tien = 0 WHERE id_hoa_don = ?;";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);

            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    //Hàm hủy hóa đơn đã phát sinh hdct;
    public int cancelInvoie2(Integer idHD, Integer idSPCT) {
        this.sql = """
            UPDATE HoaDon SET trang_thai = 3 WHERE id_hoa_don = ?;
            UPDATE HoaDonChiTiet SET trang_thai = 3 WHERE id_hoa_don = ? AND id_ctsp = ?
            """;
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);
            ps.setObject(2, idHD);
            ps.setObject(3, idSPCT);
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    //Hàm load danh sách hóa đơn chờ thanh toán.
    public ArrayList<HoaDon_Respone> getAllInvoicePending() {
        ArrayList<HoaDon_Respone> list = new ArrayList<>();
        sql = """
                SELECT dbo.HoaDon.id_hoa_don, dbo.HoaDon.ma_hoa_don, dbo.HoaDon.ho_ten_khach_hang, dbo.HoaDon.ngay_tao,
                                 dbo.HoaDon.so_dien_thoai, dbo.HoaDon.thanh_tien, dbo.HoaDon.trang_thai, dbo.HoaDon.dia_chi,
                                 dbo.NhanVien.ma_nhan_vien
                          FROM dbo.HoaDon
                          INNER JOIN dbo.KhachHang ON dbo.HoaDon.id_khach_hang = dbo.KhachHang.id_khach_hang
                          INNER JOIN dbo.NhanVien ON dbo.HoaDon.id_nhan_vien = dbo.NhanVien.id_nhan_vien
                          WHERE dbo.HoaDon.trang_thai = 2
                          ORDER BY dbo.HoaDon.ngay_tao DESC
              """;

        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                HoaDon_Respone reponse = HoaDon_Respone.builder()
                        .id(rs.getInt(1))
                        .ma(rs.getString(2))
                        .tenKhachHang(rs.getString(3))
                        .ngayTao(rs.getDate(4))
                        .SDT(rs.getString(5))
                        .tongTien(rs.getDouble(6))
                        .trangThai(rs.getInt(7))
                        .diaChi(rs.getString(8))
                        .maNhanVien(rs.getString(9))
                        .build();
                list.add(reponse);

            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return list;
    }

    //Hàm lấy số lượng hóa đơn có trong hệ thống;
    public Integer getSizeInvoice() {
        Integer result = 0;
        this.sql = "SELECT COUNT(*) from dbo.HoaDon";
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                result = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result; // Trả về số bản ghi được thêm
    }

    //Hàm lấy Hóa đơn theo id
    public HoaDon_Respone getInvoiceById(Integer idHD) {
        sql = """
            SELECT        dbo.HoaDon.id_hoa_don, dbo.HoaDon.ma_hoa_don, dbo.HoaDon.ho_ten_khach_hang, dbo.HoaDon.ngay_tao, dbo.HoaDon.so_dien_thoai, 
                          dbo.HoaDon.thanh_tien, dbo.HoaDon.trang_thai, 
                          dbo.KhachHang.dia_chi, dbo.NhanVien.ma_nhan_vien
            FROM          dbo.HoaDon 
            INNER JOIN    dbo.KhachHang ON dbo.HoaDon.id_khach_hang = dbo.KhachHang.id_khach_hang
            INNER JOIN    dbo.NhanVien ON dbo.HoaDon.id_nhan_vien = dbo.NhanVien.id_nhan_vien
            WHERE         dbo.HoaDon.id_hoa_don = ?;
              """;

        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, idHD);
            rs = ps.executeQuery();

            while (rs.next()) {
                HoaDon_Respone reponse = HoaDon_Respone.builder()
                        .id(rs.getInt(1))
                        .ma(rs.getString(2))
                        .tenKhachHang(rs.getString(3))
                        .ngayTao(rs.getDate(4))
                        .SDT(rs.getString(5))
                        .tongTien(rs.getDouble(6))
                        .trangThai(rs.getInt(7))
                        .diaChi(rs.getString(8))
                        .maNhanVien(rs.getString(9))
                        .build();
                return reponse;
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return null;
    }

    //hàm load hdct theo mã hóa đơn;
    public ArrayList<HoaDonChiTiet_Respone> getInvoiceDetailByCodeInvoice(Integer idHD) {
        ArrayList<HoaDonChiTiet_Respone> list = new ArrayList<>();
        this.sql = """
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
                    hct.id_hoa_don = ? AND hct.trang_thai = 2;
                """;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);
            rs = ps.executeQuery();

            while (rs.next()) {
                HoaDonChiTiet_Respone reponse = HoaDonChiTiet_Respone.builder()
                        .id(rs.getInt(1))
                        .maSP(rs.getString(2))
                        .tenSP(rs.getString(3))
                        .tenMau(rs.getString(4))
                        .tenSize(rs.getString(5))
                        .tenChatLieu(rs.getString(6))
                        .soLuong(rs.getInt(7))
                        .donGia(rs.getDouble(8))
                        .thanhTien(rs.getDouble(9))
                        .ctspID(rs.getInt(10))
                        .build();

                list.add(reponse);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    //Hàm lấy ra tổng tiền của hóa đơn
    public Double getTotalpriceInvoice(Integer idHD) {
        this.sql = """
                   SELECT 
                       SUM(hct.thanh_tien) AS TONG_TIEN
                   FROM 
                       HoaDon hd
                   JOIN 
                       HoaDonChiTiet hct ON hd.id_hoa_don = hct.id_hoa_don
                   WHERE 
                       hd.id_hoa_don = ?;
                   """;
        Double totalPrice = null;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);
            rs = ps.executeQuery();
            while (rs.next()) {
                totalPrice = rs.getDouble(1);
                return totalPrice;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0d;
    }

    //Hàm lấy ra giá của spct;
    public Double getPriceProductDetail(Integer idSPCT) {
        this.sql = "SELECT gia_ban from SanPhamChiTiet where id_ctsp = ?";
        Double price = null;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idSPCT);
            rs = ps.executeQuery();
            while (rs.next()) {
                price = rs.getDouble(1);
                return price;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0d;
    }

    //Hàm kiểm tra xem spct đã có trong hd chưa
    public int checkProductInInvoice(Integer idHD, Integer idSPCT) {
        this.sql = "select * from HoaDonChiTiet where HoaDonChiTiet.id_hoa_don = ? and HoaDonChiTiet.id_ctsp = ?;";
        Integer check = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);
            ps.setObject(2, idSPCT);
            rs = ps.executeQuery();
            while (rs.next()) {
                check = rs.getInt(1);
                return check;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    //Hàm lấy số lượng của hdct theo idHD và idSPCT
    public int getQuantityInvoiceDetailByIdHDAndIdSPCT(Integer idHD, Integer idSPCT) {
        this.sql = "Select so_luong from HoaDonChiTiet where id_hoa_don = ? AND id_ctsp = ?;";
        Integer quantity = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);
            ps.setObject(2, idSPCT);
            rs = ps.executeQuery();
            while (rs.next()) {
                quantity = rs.getInt(1);
                return quantity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    //Hàm lấy ra số lượng sản phẩm trong kho
    public Integer getQuantityProductDetail(Integer idSPCT) {
        this.sql = "SELECT so_luong from SanPhamChiTiet WHERE id_ctsp = ?";
        Integer quantity = null;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idSPCT);
            rs = ps.executeQuery();
            while (rs.next()) {
                quantity = rs.getInt(1);
                return quantity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    //Hàm hợp nhất spct vào hdct có spct giống nó
    public int mergeInvoiceDetail(Integer idHD, Integer idSPCT, Integer quantity, Double price) {
        this.sql = "UPDATE [dbo].[HoaDonChiTiet] SET so_luong = ?, thanh_tien = ? WHERE id_hoa_don = ? AND id_ctsp = ?";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, quantity);
            ps.setObject(2, price);
            ps.setObject(3, idHD);
            ps.setObject(4, idSPCT);
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    //Hàm update lại tổng tiền của hóa đơn
    public int updateToTalPriceInvoice(Double totalPrice, Integer idHD) {
        this.sql = "UPDATE [dbo].[HoaDon] SET thanh_tien = ? WHERE id_hoa_don = ?";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, totalPrice);
            ps.setObject(2, idHD);
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    //Hàm update lại số lượng sản phẩm trong kho;
    public int updateQuantityProductDetailInStock(Integer quantity, Integer idSPCT) {
        this.sql = "UPDATE [dbo].[SanPhamChiTiet] SET so_luong = ? WHERE id_ctsp = ?";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, quantity);
            ps.setObject(2, idSPCT);

            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    //Hàm load danh sách sản phẩm;
    public ArrayList<SanPhamChiTiet_Respone> getAllProductDetail() {
        sql = """
                   SELECT 
                                        spct.id_ctsp,
                                        sp.ma_san_pham,
                                        sp.ten_san_pham,
                                        spct.so_luong,
                                        spct.gia_ban,
                                        spct.trang_thai,
                                        ms.ten_mau,
                                        sz.ten_size,
                                        cl.ten_chat_lieu
                                    FROM SanPhamChiTiet spct
                                    JOIN SanPham sp ON spct.id_san_pham = sp.id_san_pham
                                    JOIN MauSac ms ON spct.id_mau = ms.id_mau
                                    JOIN Size sz ON spct.id_size = sz.id_size
                                    JOIN ChatLieu cl ON spct.id_chat_lieu = cl.id_chat_lieu where spct.trang_thai = 0;
                    """;
        ArrayList<SanPhamChiTiet_Respone> list = new ArrayList<>();
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                SanPhamChiTiet_Respone spctResponse = new SanPhamChiTiet_Respone(
                        rs.getInt("id_ctsp"),
                        rs.getString("ma_san_pham"),
                        rs.getString("ten_san_pham"),
                        rs.getInt("so_luong"),
                        rs.getDouble("gia_ban"),
                        rs.getInt("trang_thai"),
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

    //Hàm tạo hóa đơn chi tiết;
    public int createInvoieDetail(HoaDonChiTiet invoiceDetail) {
        this.sql = "INSERT INTO [dbo].[HoaDonChiTiet] ([id_hoa_don], [id_ctsp], [so_luong], [thanh_tien], [trang_thai]) VALUES (?, ?, ?, ?, ?)";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, invoiceDetail.getIdHD());
            ps.setObject(2, invoiceDetail.getIdSPCT());
            ps.setObject(3, invoiceDetail.getSoLuong());
            ps.setObject(4, invoiceDetail.getThanhTien());
            ps.setObject(5, invoiceDetail.getTrangThai());
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public int payment(Integer idHD, String tenKH, String sdt, Double thanhTien, Integer idKH) {
        // Cập nhật thông tin khách hàng và trạng thái hóa đơn, không thay đổi số tiền
        this.sql = """
           UPDATE [dbo].[HoaDon] 
           SET ho_ten_khach_hang = ?, 
               so_dien_thoai = ?, 
               trang_thai = 1,  -- Đánh dấu hóa đơn đã thanh toán
               id_khach_hang = ? 
           WHERE id_hoa_don = ?; 
           UPDATE HoaDonChiTiet SET trang_thai = 1 WHERE id_hoa_don = ?;
           """;
        int result = 0;
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnect.getConnection();
            con.setAutoCommit(false);  // Tắt chế độ tự động commit

            ps = con.prepareStatement(this.sql);
            ps.setObject(1, tenKH);
            ps.setObject(2, sdt);
            ps.setObject(3, idKH);  // Cập nhật thông tin khách hàng
            ps.setObject(4, idHD);   // Cập nhật hóa đơn với ID
            ps.setObject(5, idHD);   // Cập nhật chi tiết hóa đơn với ID

            result = ps.executeUpdate(); // Thực thi câu lệnh SQL

            // Nếu không có lỗi, commit giao dịch
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null) {
                    con.rollback(); // Rollback nếu có lỗi
                }
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            e.printStackTrace(); // In chi tiết lỗi
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    public int updateQuantityAndTotalPriceInvoiceDetail(Integer idSPCT, Integer idHD, Integer quantity, Double totalPrice) {
        this.sql = "UPDATE [dbo].[HoaDonChiTiet] SET so_luong = ?, thanh_tien = ? WHERE id_hoa_don = ? AND id_ctsp = ?";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, quantity);
            ps.setObject(2, totalPrice);
            ps.setObject(3, idHD);
            ps.setObject(4, idSPCT);
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public int deleteInvoiceDetail(Integer idHD, Integer idSPCT) {
        this.sql = "DELETE FROM [dbo].[HOADONCHITIET] WHERE id_hoa_don = ? AND id_ctsp = ?";
        int result = 0;
        try {
            con = DBConnect.getConnection();
            ps = con.prepareStatement(this.sql);
            ps.setObject(1, idHD);
            ps.setObject(2, idSPCT);
            result = ps.executeUpdate(); // Thực thi câu lệnh SQL
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối và tài nguyên
            try {
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

}
