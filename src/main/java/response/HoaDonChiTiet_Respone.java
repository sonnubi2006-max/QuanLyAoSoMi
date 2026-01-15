/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package response;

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
public class HoaDonChiTiet_Respone {
    private Integer id;

    private String maSP;

    private String tenSP;

    private Integer soLuong;
    
    private double donGia;

    private Double thanhTien;

    private Integer hoaDonID;

    private Integer ctspID;
    
    private String tenMau;
    
    private String tenSize;
    
    private String tenChatLieu;
}
