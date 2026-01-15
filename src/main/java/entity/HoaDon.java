/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;


import java.util.Date;
import lombok.*;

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
public class HoaDon {
    private Integer idHoaDon;           // ID của hóa đơn
    private String maHoaDon;           // Mã hóa đơn
    private Date ngayTao;              // Ngày tạo hóa đơn
    private String hoTenKhachHang;     // Họ tên khách hàng
    private String diaChi;             // Địa chỉ khách hàng
    private String soDienThoai;        // Số điện thoại khách hàng
    private double thanhTien;          // Tổng tiền thanh toán
    private Integer idKhachHang;       // ID khách hàng (khóa ngoại)
    private Integer idNhanVien;        // ID nhân viên (khóa ngoại)
    private Integer trangThai; 
    
}
