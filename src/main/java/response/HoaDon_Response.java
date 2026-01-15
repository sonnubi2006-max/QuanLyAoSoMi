/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package response;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor  // contructor full tham so
@NoArgsConstructor  // contrucor k tham so
@Getter
@Setter
@ToString
@Builder  

/**
 *
 * @author Admin
 */
public class HoaDon_Response {
    private Integer id;                      // id_hoa_don
    private String ma;                       // ma_hoa_don
    private Date ngayTao;                    // ngay_tao
    private String hoTenKhachHang;           // ho_ten_khach_hang
    private String diaChi;                   // dia_chi
    private String sdt;                      // so_dien_thoai
    private double thanhTien;                // thanh_tien
    private Integer idKhachHang;             // id_khach_hang
    private Integer idNhanVien;              // id_nhan_vien
    private Integer trangThai;               // trang_thai
    private String maKhachHang;              // ma_khach_hang
    private String maNhanVien;               // ma_nhan_vien
    private String tenNhanVien;
}
