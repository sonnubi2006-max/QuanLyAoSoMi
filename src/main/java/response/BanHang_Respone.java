/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package response;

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
public class BanHang_Respone {
    private Integer id;

    private String ma;

    private Date ngayDatHang;

    private Integer trangThai;

    private Integer idNhanVien;
    
    private String maNhanVien;

    private Integer soLuong;
}
