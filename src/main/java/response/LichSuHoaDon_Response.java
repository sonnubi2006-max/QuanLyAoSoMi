/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package response;

import java.math.BigDecimal;
import java.util.Date;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
/**
 *
 * @author Admin
 */
public class LichSuHoaDon_Response {
    private Integer id;

    private String ma;

    private Date ngayTao;

    private boolean trangThai;

    private Integer idKhachHang;

    private Integer idNhanVien;

    private String maKhachHang;

    private String hoTenKhachHang;

    private String maNhanVien;

    private String tenNhanVien;
    
   private BigDecimal thanhtien; 
    
    private Integer hoaDonID;
}
