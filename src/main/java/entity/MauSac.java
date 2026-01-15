/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
import java.util.Objects;

/**
 *
 * @author THUY DUONG
 */
public class MauSac {
    private int id;
    private String maMau;
    private String tenMau;

    public MauSac() {
    }

    public MauSac(int id, String maMau, String tenMau) {
        this.id = id;
        this.maMau = maMau;
        this.tenMau = tenMau;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaMau() {
        return maMau;
    }

    public void setMaMau(String maMau) {
        this.maMau = maMau;
    }

    public String getTenMau() {
        return tenMau;
    }

    public void setTenMau(String tenMau) {
        this.tenMau = tenMau;
    }

     @Override
    public String toString() {
        return tenMau;
    }

    // Override phương thức hashCode()
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + this.id;
        hash = 31 * hash + (this.maMau != null ? this.maMau.hashCode() : 0);
        hash = 31 * hash + (this.tenMau != null ? this.tenMau.hashCode() : 0);
        return hash;
    }

    // Override phương thức equals() để so sánh đối tượng MauSac
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final MauSac other = (MauSac) obj;
        return this.id == other.id 
                && Objects.equals(this.maMau, other.maMau) 
                && Objects.equals(this.tenMau, other.tenMau);
    }
}

